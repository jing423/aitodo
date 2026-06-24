package com.demo.todo.util;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class PasswordEncoderUtil {
    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        String password = "123456";
        String encoded = encoder.encode(password);
        System.out.println("Encoded password for '" + password + "': " + encoded);
        System.out.println("Matches: " + encoder.matches(password, encoded));
    }
}
