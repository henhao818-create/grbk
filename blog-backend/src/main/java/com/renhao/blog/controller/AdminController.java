package com.renhao.blog.controller;

import com.renhao.blog.common.Result;
import com.renhao.blog.dto.LoginDTO;
import com.renhao.blog.entity.Article;
import com.renhao.blog.service.ArticleService;
import com.renhao.blog.service.CategoryService;
import com.renhao.blog.service.TagService;
import com.renhao.blog.service.UserService;
import com.renhao.blog.vo.DashboardVO;
import com.renhao.blog.vo.LoginVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@Tag(name = "管理后台")
@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final UserService userService;
    private final ArticleService articleService;
    private final CategoryService categoryService;
    private final TagService tagService;

    public AdminController(UserService userService, ArticleService articleService,
                           CategoryService categoryService, TagService tagService) {
        this.userService = userService;
        this.articleService = articleService;
        this.categoryService = categoryService;
        this.tagService = tagService;
    }

    @Operation(summary = "管理员登录")
    @PostMapping("/login")
    public Result<LoginVO> login(@Valid @RequestBody LoginDTO dto) {
        return Result.success(userService.login(dto));
    }

    @Operation(summary = "仪表盘数据")
    @GetMapping("/dashboard")
    public Result<DashboardVO> dashboard() {
        long articleCount = articleService.count();
        long categoryCount = categoryService.count();
        long tagCount = tagService.count();
        long totalViews = articleService.list().stream()
                .mapToLong(Article::getViewCount).sum();
        return Result.success(DashboardVO.builder()
                .articleCount(articleCount)
                .categoryCount(categoryCount)
                .tagCount(tagCount)
                .totalViews(totalViews)
                .build());
    }
}
