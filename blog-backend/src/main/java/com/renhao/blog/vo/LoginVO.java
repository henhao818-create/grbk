package com.renhao.blog.vo;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class LoginVO {
    private String token;
    private String nickname;
    private String avatar;
}
