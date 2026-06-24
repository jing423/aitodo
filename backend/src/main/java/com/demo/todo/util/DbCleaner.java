package com.demo.todo.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class DbCleaner {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/ai_todo?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
        String user = "root";
        String password = "123456";
        
        try (Connection conn = DriverManager.getConnection(url, user, password);
             Statement stmt = conn.createStatement()) {
            
            stmt.execute("DELETE FROM todo");
            stmt.execute("DELETE FROM user");
            stmt.execute("ALTER TABLE user AUTO_INCREMENT = 1");
            stmt.execute("ALTER TABLE todo AUTO_INCREMENT = 1");
            System.out.println("✅ 数据库已清理");
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
