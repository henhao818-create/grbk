package com.renhao.blog.config;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.renhao.blog.entity.User;
import com.renhao.blog.mapper.UserMapper;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserMapper userMapper;

    public DataInitializer(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    @Override
    public void run(String... args) {
        // 确保管理员账号密码正确编码
        User admin = userMapper.selectOne(
                new LambdaQueryWrapper<User>().eq(User::getUsername, "admin"));
        if (admin != null) {
            BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
            // 如果密码没有正确编码，重新编码
            if (!admin.getPassword().startsWith("$2a$") || admin.getPassword().length() < 50) {
                admin.setPassword(encoder.encode("admin123"));
                userMapper.updateById(admin);
                System.out.println(">>> 管理员密码已重置为: admin123");
            }
        }
        System.out.println(">>> 后端启动成功! API文档: http://localhost:8080/doc.html");
    }
}
