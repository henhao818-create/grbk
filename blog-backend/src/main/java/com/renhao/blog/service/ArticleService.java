package com.renhao.blog.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.renhao.blog.common.PageResult;
import com.renhao.blog.dto.ArticleDTO;
import com.renhao.blog.entity.Article;

import java.util.List;

public interface ArticleService extends IService<Article> {
    PageResult<Article> getArticlePage(Long categoryId, Integer isPublished, String keyword, Integer current, Integer size);
    Article getArticleDetail(Long id);
    void createArticle(ArticleDTO dto);
    void updateArticle(ArticleDTO dto);
    void deleteArticle(Long id);
    List<Article> getHotArticles(Integer limit);
    void incrementViewCount(Long id);
}
