package com.renhao.blog.controller;

import com.renhao.blog.common.Result;
import com.renhao.blog.dto.TagDTO;
import com.renhao.blog.entity.Tag;
import com.renhao.blog.service.TagService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@io.swagger.v3.oas.annotations.tags.Tag(name = "标签管理")
@RestController
@RequestMapping("/api")
public class TagController {

    private final TagService tagService;

    public TagController(TagService tagService) {
        this.tagService = tagService;
    }

    @Operation(summary = "获取标签列表(前台)")
    @GetMapping("/tags")
    public Result<List<Tag>> tagList() {
        return Result.success(tagService.getTagList());
    }

    @Operation(summary = "新增标签")
    @PostMapping("/admin/tags")
    public Result<Void> createTag(@Valid @RequestBody TagDTO dto) {
        tagService.createTag(dto);
        return Result.success();
    }

    @Operation(summary = "修改标签")
    @PutMapping("/admin/tags")
    public Result<Void> updateTag(@Valid @RequestBody TagDTO dto) {
        tagService.updateTag(dto);
        return Result.success();
    }

    @Operation(summary = "删除标签")
    @DeleteMapping("/admin/tags/{id}")
    public Result<Void> deleteTag(@PathVariable Long id) {
        tagService.deleteTag(id);
        return Result.success();
    }
}
