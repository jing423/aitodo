package com.demo.todo.service;
import com.demo.todo.entity.Todo;
import com.demo.todo.mapper.TodoMapper;
import com.demo.todo.util.AiHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class TodoService {
    @Autowired private TodoMapper todoMapper;
    @Autowired private AiHelper aiHelper;

    public List<Todo> getTodosByUser(Integer userId, String role) {
        if ("ADMIN".equals(role)) return todoMapper.findAll();
        return todoMapper.findByCreatorId(userId);
    }

    public Todo createTodo(Todo todo, Integer creatorId) {
        todo.setCreatorId(creatorId);
        todo.setStatus("DRAFT");
        aiHelper.enhanceTodo(todo);
        todoMapper.insert(todo);
        return todo;
    }

    public Todo updateTodo(Todo todo, Integer userId, String role) {
        Todo old = todoMapper.findById(todo.getId());
        if (old == null) return null;
        if (!old.getCreatorId().equals(userId) && !"ADMIN".equals(role)) return null;
        todo.setCreatorId(old.getCreatorId());
        todoMapper.update(todo);
        return todo;
    }

    public boolean deleteTodo(Integer id, Integer userId, String role) {
        Todo old = todoMapper.findById(id);
        if (old == null) return false;
        if (!old.getCreatorId().equals(userId) && !"ADMIN".equals(role)) return false;
        // ⚠️ 业务规则：进行中的待办不能删除
        if ("IN_PROGRESS".equals(old.getStatus())) return false;
        todoMapper.deleteById(id);
        return true;
    }

    public Todo changeStatus(Integer id, String newStatus, Integer userId, String role) {
        Todo todo = todoMapper.findById(id);
        if (todo == null) return null;
        if (!todo.getCreatorId().equals(userId) && !"ADMIN".equals(role)) return null;
        if ("COMPLETED".equals(todo.getStatus()) && !"ARCHIVED".equals(newStatus)) return null;
        if ("ARCHIVED".equals(todo.getStatus())) return null;
        todo.setStatus(newStatus);
        todoMapper.update(todo);
        return todo;
    }

    public Todo aiEnhance(Todo todo) {
        aiHelper.enhanceTodo(todo);
        return todo;
    }
}