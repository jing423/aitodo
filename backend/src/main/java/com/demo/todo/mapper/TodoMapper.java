package com.demo.todo.mapper;
import com.demo.todo.entity.Todo;
import org.apache.ibatis.annotations.*;
import java.util.List;
@Mapper
public interface TodoMapper {
    @Select("SELECT * FROM todo WHERE id = #{id}")
    Todo findById(Integer id);
    
    @Select("SELECT * FROM todo WHERE creator_id = #{creatorId} ORDER BY created_at DESC")
    List<Todo> findByCreatorId(Integer creatorId);
    
    @Select("SELECT * FROM todo ORDER BY created_at DESC")
    List<Todo> findAll();
    
    @Insert("INSERT INTO todo(title,description,priority,category,status,creator_id) VALUES(#{title},#{description},#{priority},#{category},#{status},#{creatorId})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Todo todo);
    
    @Update("UPDATE todo SET title=#{title}, description=#{description}, priority=#{priority}, category=#{category}, status=#{status} WHERE id=#{id}")
    int update(Todo todo);
    
    @Delete("DELETE FROM todo WHERE id=#{id}")
    int deleteById(Integer id);
}
