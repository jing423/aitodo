package com.demo.todo.controller;
import com.demo.todo.entity.Todo;
import com.demo.todo.service.TodoService;
import com.demo.todo.util.JwtUtil;
import io.jsonwebtoken.Claims;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import javax.servlet.http.HttpServletRequest;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
@RestController
@RequestMapping("/api/todos")
public class TodoController {
    @Autowired
    private TodoService todoService;
    @Autowired
    private JwtUtil jwtUtil;
    // 从token解析用户ID、角色
    private Integer getUserId(HttpServletRequest request) {
        String token = request.getHeader("Authorization").substring(7);
        Claims claims = jwtUtil.parseToken(token);
        return claims.get("userId",Integer.class);
    }
    private String getRole(HttpServletRequest request) {
        String token = request.getHeader("Authorization").substring(7);
        Claims claims = jwtUtil.parseToken(token);
        return claims.get("role", String.class);
    }
    @GetMapping
    public List<Todo> list(HttpServletRequest req) {
        return todoService.getTodosByUser(getUserId(req), getRole(req));
    }
    @PostMapping
    public Todo create(@RequestBody Todo todo, HttpServletRequest req) {
        return todoService.createTodo(todo, getUserId(req));
    }
    @PutMapping("/{id}")
    public Todo update(@PathVariable Integer id, @RequestBody Todo todo, HttpServletRequest req) {
        todo.setId(id);
        return todoService.updateTodo(todo, getUserId(req), getRole(req));
    }
    @DeleteMapping("/{id}")
    public Map<String, Object> delete(@PathVariable Integer id, HttpServletRequest req) {
        boolean ok = todoService.deleteTodo(id, getUserId(req), getRole(req));
        Map<String, Object> res = new HashMap<>();
        res.put("success", ok);
        res.put("message", ok ? "删除成功" : "删除失败(进行中不可删/无权限)");
        return res;
    }
    @PutMapping("/{id}/status")
    public Todo changeStatus(@PathVariable Integer id, @RequestBody Map<String, String> payload, HttpServletRequest req) {
        return todoService.changeStatus(id, payload.get("status"), getUserId(req), getRole(req));
    }
    @PostMapping("/ai-enhance")
    public Todo aiAuto(@RequestBody Todo todo){
        return todoService.aiEnhance(todo);
    }
}