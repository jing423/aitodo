package com.demo.todo.service;
import com.demo.todo.entity.User;
import com.demo.todo.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
@Service
public class UserService {
    @Autowired private UserMapper userMapper;
    private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public User findByUsername(String username) { return userMapper.findByUsername(username); }

    public boolean register(String username, String password) {
        if (userMapper.findByUsername(username) != null) return false;
        User u = new User();
        u.setUsername(username);
        u.setPassword(encoder.encode(password));
        u.setRole("USER");
        userMapper.insert(u);
        return true;
    }

    public boolean checkPwd(String raw, String encoded) { return encoder.matches(raw, encoded); }
}
