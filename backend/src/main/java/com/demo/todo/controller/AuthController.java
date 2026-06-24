package com.demo.todo.controller;
import com.demo.todo.entity.User;
import com.demo.todo.service.UserService;
import com.demo.todo.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.HashMap;
import java.util.Map;
@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @Autowired
    private UserService userService;
    @Autowired
    private JwtUtil jwtUtil;
    @PostMapping("/register")
    public Map<String, Object> register(@RequestBody User user) {
        boolean success = userService.register(user.getUsername(), user.getPassword());
        Map<String, Object> res = new HashMap<>();
        res.put("success", success);
        res.put("message", success ? "注册成功" : "用户名已存在");
        return res;
    }
    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody User user) {
        User dbUser = userService.findByUsername(user.getUsername());
        Map<String, Object> res = new HashMap<>();
        if (dbUser != null && userService.checkPwd(user.getPassword(), dbUser.getPassword())) {
            String token = jwtUtil.generateToken(dbUser.getId(), dbUser.getUsername(), dbUser.getRole());
            res.put("success", true);
            res.put("token", token);
            res.put("username", dbUser.getUsername());
            res.put("role", dbUser.getRole());
            res.put("userId",dbUser.getId());
        } else {
            res.put("success", false);
            res.put("message", "用户名或密码错误");
        }
        return res;
    }
}