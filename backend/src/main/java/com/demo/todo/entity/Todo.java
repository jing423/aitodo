package com.demo.todo.entity;
import lombok.Data;
import java.util.Date;
@Data
public class Todo {
    private Integer id;
    private String title;
    private String description;
    private String priority;   // LOW, MID, HIGH
    private String category;   // WORK, STUDY, LIFE, OTHER
    private String status;     // DRAFT, IN_PROGRESS, COMPLETED, ARCHIVED
    private Integer creatorId;
    private Date createdAt;
    private Date updatedAt;
}