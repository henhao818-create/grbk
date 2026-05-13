package com.renhao.blog.controller;

import com.renhao.blog.common.Result;
import com.renhao.blog.dto.CategoryDTO;
import com.renhao.blog.entity.Category;
import com.renhao.blog.service.CategoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "分类管理")
@RestController
@RequestMapping("/api")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @Operation(summary = "获取分类列表(前台)")
    @GetMapping("/categories")
    public Result<List<Category>> categoryList() {
        return Result.success(categoryService.getCategoryList());
    }

    @Operation(summary = "新增分类")
    @PostMapping("/admin/categories")
    public Result<Void> createCategory(@Valid @RequestBody CategoryDTO dto) {
        categoryService.createCategory(dto);
        return Result.success();
    }

    @Operation(summary = "修改分类")
    @PutMapping("/admin/categories")
    public Result<Void> updateCategory(@Valid @RequestBody CategoryDTO dto) {
        categoryService.updateCategory(dto);
        return Result.success();
    }

    @Operation(summary = "删除分类")
    @DeleteMapping("/admin/categories/{id}")
    public Result<Void> deleteCategory(@PathVariable Long id) {
        categoryService.deleteCategory(id);
        return Result.success();
    }
}
