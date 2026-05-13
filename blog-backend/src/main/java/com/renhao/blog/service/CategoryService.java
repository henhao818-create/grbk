package com.renhao.blog.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.renhao.blog.dto.CategoryDTO;
import com.renhao.blog.entity.Category;

import java.util.List;

public interface CategoryService extends IService<Category> {
    List<Category> getCategoryList();
    void createCategory(CategoryDTO dto);
    void updateCategory(CategoryDTO dto);
    void deleteCategory(Long id);
}
