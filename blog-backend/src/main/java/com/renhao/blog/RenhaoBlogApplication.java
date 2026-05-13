package com.renhao.blog;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.renhao.blog.mapper")
public class RenhaoBlogApplication {
    public static void main(String[] args) {
        SpringApplication.run(RenhaoBlogApplication.class, args);
    }
}
