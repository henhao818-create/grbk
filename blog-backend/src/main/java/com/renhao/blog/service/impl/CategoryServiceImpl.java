package com.renhao.blog.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.renhao.blog.dto.CategoryDTO;
import com.renhao.blog.entity.Article;
import com.renhao.blog.entity.Category;
import com.renhao.blog.exception.BusinessException;
import com.renhao.blog.mapper.ArticleMapper;
import com.renhao.blog.mapper.CategoryMapper;
import com.renhao.blog.service.CategoryService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceImpl extends ServiceImpl<CategoryMapper, Category> implements CategoryService {

    private final CategoryMapper categoryMapper;
    private final ArticleMapper articleMapper;

    public CategoryServiceImpl(CategoryMapper categoryMapper, ArticleMapper articleMapper) {
        this.categoryMapper = categoryMapper;
        this.articleMapper = articleMapper;
    }

    @Override
    public List<Category> getCategoryList() {
        return categoryMapper.selectCategoryListWithCount();
    }

    @Override
    public void createCategory(CategoryDTO dto) {
        long count = count(new LambdaQueryWrapper<Category>().eq(Category::getName, dto.getName()));
        if (count > 0) {
            throw new BusinessException("分类名称已存在");
        }
        Category category = new Category();
        category.setName(dto.getName());
        category.setDescription(dto.getDescription());
        category.setSort(dto.getSort() != null ? dto.getSort() : 0);
        save(category);
    }

    @Override
    public void updateCategory(CategoryDTO dto) {
        Category category = getById(dto.getId());
        if (category == null) {
            throw new BusinessException("分类不存在");
        }
        category.setName(dto.getName());
        category.setDescription(dto.getDescription());
        category.setSort(dto.getSort());
        updateById(category);
    }

    @Override
    public void deleteCategory(Long id) {
        long count = articleMapper.selectCount(
                new LambdaQueryWrapper<Article>().eq(Article::getCategoryId, id));
        if (count > 0) {
            throw new BusinessException("该分类下存在文章，无法删除");
        }
        removeById(id);
    }
}
