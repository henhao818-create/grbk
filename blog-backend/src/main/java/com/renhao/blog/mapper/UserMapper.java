package com.renhao.blog.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.renhao.blog.entity.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper extends BaseMapper<User> {
}
