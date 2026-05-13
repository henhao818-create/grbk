package com.renhao.blog.controller;

import com.renhao.blog.common.PageResult;
import com.renhao.blog.common.Result;
import com.renhao.blog.dto.ArticleDTO;
import com.renhao.blog.entity.Article;
import com.renhao.blog.service.ArticleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

@Tag(name = "文章管理")
@RestController
@RequestMapping("/api")
public class ArticleController {

    private final ArticleService articleService;

    @Value("${upload.path}")
    private String uploadPath;

    public ArticleController(ArticleService articleService) {
        this.articleService = articleService;
    }

    // ============ 后台管理接口 ============

    @Operation(summary = "分页查询文章(后台)")
    @GetMapping("/admin/articles")
    public Result<PageResult<Article>> adminArticlePage(
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false) Integer isPublished,
            @RequestParam(required = false) String keyword,
            @RequestParam(defaultValue = "1") Integer current,
            @RequestParam(defaultValue = "10") Integer size) {
        return Result.success(articleService.getArticlePage(categoryId, isPublished, keyword, current, size));
    }

    @Operation(summary = "获取文章详情(后台)")
    @GetMapping("/admin/articles/{id}")
    public Result<Article> adminArticleDetail(@PathVariable Long id) {
        return Result.success(articleService.getArticleDetail(id));
    }

    @Operation(summary = "新增文章")
    @PostMapping("/admin/articles")
    public Result<Void> createArticle(@Valid @RequestBody ArticleDTO dto) {
        articleService.createArticle(dto);
        return Result.success();
    }

    @Operation(summary = "修改文章")
    @PutMapping("/admin/articles")
    public Result<Void> updateArticle(@Valid @RequestBody ArticleDTO dto) {
        articleService.updateArticle(dto);
        return Result.success();
    }

    @Operation(summary = "删除文章")
    @DeleteMapping("/admin/articles/{id}")
    public Result<Void> deleteArticle(@PathVariable Long id) {
        articleService.deleteArticle(id);
        return Result.success();
    }

    @Operation(summary = "上传封面图片")
    @PostMapping("/admin/upload")
    public Result<String> upload(@RequestParam("file") MultipartFile file) throws IOException {
        String originalName = file.getOriginalFilename();
        String suffix = originalName != null ? originalName.substring(originalName.lastIndexOf(".")) : ".jpg";
        String fileName = UUID.randomUUID().toString().replace("-", "") + suffix;

        File dir = new File(uploadPath);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        file.transferTo(new File(dir, fileName));
        return Result.success("/uploads/" + fileName);
    }

    // ============ 前台接口 ============

    @Operation(summary = "文章分页列表(前台)")
    @GetMapping("/articles")
    public Result<PageResult<Article>> articlePage(
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false) Long tagId,
            @RequestParam(required = false) String keyword,
            @RequestParam(defaultValue = "1") Integer current,
            @RequestParam(defaultValue = "10") Integer size) {
        return Result.success(articleService.getArticlePage(categoryId, 1, keyword, current, size));
    }

    @Operation(summary = "文章详情(前台)")
    @GetMapping("/articles/{id}")
    public Result<Article> articleDetail(@PathVariable Long id) {
        articleService.incrementViewCount(id);
        return Result.success(articleService.getArticleDetail(id));
    }

    @Operation(summary = "热门文章")
    @GetMapping("/articles/hot")
    public Result<?> hotArticles(@RequestParam(defaultValue = "5") Integer limit) {
        return Result.success(articleService.getHotArticles(limit));
    }
}
