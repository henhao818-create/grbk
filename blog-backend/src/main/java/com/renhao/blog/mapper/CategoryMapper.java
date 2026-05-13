package com.renhao.blog.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.renhao.blog.entity.Category;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface CategoryMapper extends BaseMapper<Category> {

    @Select("SELECT c.*, (SELECT COUNT(*) FROM blog_article a WHERE a.category_id = c.id AND a.deleted = 0) as article_count " +
            "FROM blog_category c WHERE c.deleted = 0 ORDER BY c.sort ASC")
    List<Category> selectCategoryListWithCount();
}
