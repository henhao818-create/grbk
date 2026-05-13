package com.renhao.blog.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.renhao.blog.common.PageResult;
import com.renhao.blog.dto.ArticleDTO;
import com.renhao.blog.entity.Article;
import com.renhao.blog.entity.ArticleTag;
import com.renhao.blog.exception.BusinessException;
import com.renhao.blog.mapper.ArticleMapper;
import com.renhao.blog.mapper.ArticleTagMapper;
import com.renhao.blog.mapper.TagMapper;
import com.renhao.blog.service.ArticleService;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.concurrent.TimeUnit;

@Service
public class ArticleServiceImpl extends ServiceImpl<ArticleMapper, Article> implements ArticleService {

    private final ArticleMapper articleMapper;
    private final ArticleTagMapper articleTagMapper;
    private final TagMapper tagMapper;
    private final RedisTemplate<String, Object> redisTemplate;

    private static final String VIEW_COUNT_KEY = "blog:article:view:";
    private static final String HOT_ARTICLES_KEY = "blog:articles:hot";

    public ArticleServiceImpl(ArticleMapper articleMapper, ArticleTagMapper articleTagMapper,
                              TagMapper tagMapper, RedisTemplate<String, Object> redisTemplate) {
        this.articleMapper = articleMapper;
        this.articleTagMapper = articleTagMapper;
        this.tagMapper = tagMapper;
        this.redisTemplate = redisTemplate;
    }

    @Override
    public PageResult<Article> getArticlePage(Long categoryId, Integer isPublished, String keyword, Integer current, Integer size) {
        Page<Article> page = new Page<>(current, size);
        IPage<Article> result = articleMapper.selectArticlePage(page, categoryId, isPublished, keyword);
        result.getRecords().forEach(article ->
                article.setTags(tagMapper.selectTagsByArticleId(article.getId())));
        return new PageResult<>(result.getRecords(), result.getTotal(), result.getCurrent(), result.getSize());
    }

    @Override
    public Article getArticleDetail(Long id) {
        Article article = articleMapper.selectArticlePage(new Page<>(1, 1), null, null, null)
                .getRecords().stream().filter(a -> a.getId().equals(id)).findFirst().orElse(null);
        if (article == null) {
            article = getById(id);
            if (article == null) {
                throw new BusinessException("文章不存在");
            }
        }
        article.setTags(tagMapper.selectTagsByArticleId(id));
        // 从Redis获取浏览量
        String viewKey = VIEW_COUNT_KEY + id;
        Object viewCount = redisTemplate.opsForValue().get(viewKey);
        if (viewCount != null) {
            article.setViewCount(Integer.parseInt(viewCount.toString()));
        }
        return article;
    }

    @Override
    @Transactional
    public void createArticle(ArticleDTO dto) {
        Article article = new Article();
        article.setTitle(dto.getTitle());
        article.setContent(dto.getContent());
        article.setContentHtml(dto.getContentHtml());
        article.setSummary(dto.getSummary());
        article.setCoverImage(dto.getCoverImage());
        article.setCategoryId(dto.getCategoryId());
        article.setIsTop(dto.getIsTop() != null ? dto.getIsTop() : 0);
        article.setIsPublished(dto.getIsPublished() != null ? dto.getIsPublished() : 1);
        article.setViewCount(0);
        article.setLikeCount(0);
        articleMapper.insert(article);

        // 保存文章标签关联
        if (dto.getTagIds() != null && !dto.getTagIds().isEmpty()) {
            for (Long tagId : dto.getTagIds()) {
                ArticleTag at = new ArticleTag();
                at.setArticleId(article.getId());
                at.setTagId(tagId);
                articleTagMapper.insert(at);
            }
        }
    }

    @Override
    @Transactional
    public void updateArticle(ArticleDTO dto) {
        Article article = getById(dto.getId());
        if (article == null) {
            throw new BusinessException("文章不存在");
        }
        article.setTitle(dto.getTitle());
        article.setContent(dto.getContent());
        article.setContentHtml(dto.getContentHtml());
        article.setSummary(dto.getSummary());
        article.setCoverImage(dto.getCoverImage());
        article.setCategoryId(dto.getCategoryId());
        article.setIsTop(dto.getIsTop());
        article.setIsPublished(dto.getIsPublished());
        articleMapper.updateById(article);

        // 更新标签关联
        articleTagMapper.deleteByArticleId(article.getId());
        if (dto.getTagIds() != null && !dto.getTagIds().isEmpty()) {
            for (Long tagId : dto.getTagIds()) {
                ArticleTag at = new ArticleTag();
                at.setArticleId(article.getId());
                at.setTagId(tagId);
                articleTagMapper.insert(at);
            }
        }
    }

    @Override
    @Transactional
    public void deleteArticle(Long id) {
        articleMapper.deleteById(id);
        articleTagMapper.deleteByArticleId(id);
        redisTemplate.delete(VIEW_COUNT_KEY + id);
    }

    @Override
    public List<Article> getHotArticles(Integer limit) {
        // 先从缓存取
        @SuppressWarnings("unchecked")
        List<Article> cached = (List<Article>) redisTemplate.opsForValue().get(HOT_ARTICLES_KEY);
        if (cached != null && !cached.isEmpty()) {
            return cached.subList(0, Math.min(limit, cached.size()));
        }
        List<Article> articles = articleMapper.selectHotArticles(10);
        redisTemplate.opsForValue().set(HOT_ARTICLES_KEY, articles, 30, TimeUnit.MINUTES);
        return articles.subList(0, Math.min(limit, articles.size()));
    }

    @Override
    public void incrementViewCount(Long id) {
        String key = VIEW_COUNT_KEY + id;
        redisTemplate.opsForValue().increment(key);
    }
}
