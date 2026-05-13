package com.renhao.blog.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.renhao.blog.dto.TagDTO;
import com.renhao.blog.entity.Tag;
import com.renhao.blog.exception.BusinessException;
import com.renhao.blog.mapper.TagMapper;
import com.renhao.blog.service.TagService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TagServiceImpl extends ServiceImpl<TagMapper, Tag> implements TagService {

    private final TagMapper tagMapper;

    public TagServiceImpl(TagMapper tagMapper) {
        this.tagMapper = tagMapper;
    }

    @Override
    public List<Tag> getTagList() {
        return tagMapper.selectTagListWithCount();
    }

    @Override
    public void createTag(TagDTO dto) {
        long count = count(new LambdaQueryWrapper<Tag>().eq(Tag::getName, dto.getName()));
        if (count > 0) {
            throw new BusinessException("标签名称已存在");
        }
        Tag tag = new Tag();
        tag.setName(dto.getName());
        save(tag);
    }

    @Override
    public void updateTag(TagDTO dto) {
        Tag tag = getById(dto.getId());
        if (tag == null) {
            throw new BusinessException("标签不存在");
        }
        tag.setName(dto.getName());
        updateById(tag);
    }

    @Override
    public void deleteTag(Long id) {
        removeById(id);
    }
}
