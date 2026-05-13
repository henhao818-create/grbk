package com.renhao.blog.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.renhao.blog.entity.Tag;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface TagMapper extends BaseMapper<Tag> {

    @Select("SELECT t.*, (SELECT COUNT(*) FROM blog_article_tag at2 WHERE at2.tag_id = t.id) as article_count " +
            "FROM blog_tag t WHERE t.deleted = 0")
    List<Tag> selectTagListWithCount();

    @Select("SELECT t.* FROM blog_tag t INNER JOIN blog_article_tag at2 ON t.id = at2.tag_id WHERE at2.article_id = #{articleId} AND t.deleted = 0")
    List<Tag> selectTagsByArticleId(Long articleId);
}
