package com.renhao.blog.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.renhao.blog.entity.Article;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface ArticleMapper extends BaseMapper<Article> {

    /** 分页查询文章(带分类名) */
    @Select("<script>" +
            "SELECT a.*, c.name as category_name FROM blog_article a " +
            "LEFT JOIN blog_category c ON a.category_id = c.id " +
            "WHERE a.deleted = 0 " +
            "<if test='categoryId != null'> AND a.category_id = #{categoryId} </if>" +
            "<if test='isPublished != null'> AND a.is_published = #{isPublished} </if>" +
            "<if test='keyword != null and keyword != \"\"'> AND a.title LIKE CONCAT('%', #{keyword}, '%') </if>" +
            "ORDER BY a.is_top DESC, a.create_time DESC" +
            "</script>")
    IPage<Article> selectArticlePage(Page<Article> page,
                                      @Param("categoryId") Long categoryId,
                                      @Param("isPublished") Integer isPublished,
                                      @Param("keyword") String keyword);

    /** 查询热门文章(按浏览量排序) */
    @Select("SELECT a.*, c.name as category_name FROM blog_article a " +
            "LEFT JOIN blog_category c ON a.category_id = c.id " +
            "WHERE a.deleted = 0 AND a.is_published = 1 " +
            "ORDER BY a.view_count DESC LIMIT #{limit}")
    List<Article> selectHotArticles(@Param("limit") Integer limit);
}
