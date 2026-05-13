package com.renhao.blog.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.renhao.blog.entity.ArticleTag;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ArticleTagMapper extends BaseMapper<ArticleTag> {

    @Delete("DELETE FROM blog_article_tag WHERE article_id = #{articleId}")
    int deleteByArticleId(Long articleId);
}
