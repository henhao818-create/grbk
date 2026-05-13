package com.renhao.blog.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.renhao.blog.dto.TagDTO;
import com.renhao.blog.entity.Tag;

import java.util.List;

public interface TagService extends IService<Tag> {
    List<Tag> getTagList();
    void createTag(TagDTO dto);
    void updateTag(TagDTO dto);
    void deleteTag(Long id);
}
