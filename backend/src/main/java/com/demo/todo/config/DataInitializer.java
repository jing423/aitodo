package com.demo.todo.config;

import com.demo.todo.entity.User;
import com.demo.todo.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        User existingAdmin = userMapper.findByUsername("admin");
        if (existingAdmin != null) {
            if (!passwordEncoder.matches("123456", existingAdmin.getPassword())) {
                existingAdmin.setPassword(passwordEncoder.encode("123456"));
                userMapper.updatePassword(existingAdmin);
                System.out.println("✅ 管理员密码已更新");
            }
        } else {
            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("123456"));
            admin.setRole("ADMIN");
            userMapper.insert(admin);
            System.out.println("✅ 管理员账号已创建: admin/123456");
        }
        
        User existingUser = userMapper.findByUsername("user");
        if (existingUser != null) {
            if (!passwordEncoder.matches("123456", existingUser.getPassword())) {
                existingUser.setPassword(passwordEncoder.encode("123456"));
                userMapper.updatePassword(existingUser);
                System.out.println("✅ 用户密码已更新");
            }
        } else {
            User user = new User();
            user.setUsername("user");
            user.setPassword(passwordEncoder.encode("123456"));
            user.setRole("USER");
            userMapper.insert(user);
            System.out.println("✅ 用户账号已创建: user/123456");
        }
    }
}
