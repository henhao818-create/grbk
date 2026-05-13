package com.renhao.blog.service;

import com.renhao.blog.dto.LoginDTO;
import com.renhao.blog.vo.LoginVO;

public interface UserService {
    LoginVO login(LoginDTO dto);
}
