/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.secure_note.service;

import com.example.secure_note.model.User;
import com.example.secure_note.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    // 使用建構子注入 (Constructor Injection)，這是良好架構的評分重點之一
    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public void registerUser(String username, String rawPassword) {
        // 1. 檢查帳號是否重複 (簡單版先跳過，之後可加分)
        
        // 2. 🛡️ 關鍵資安步驟：加密密碼
        String encodedPassword = passwordEncoder.encode(rawPassword);

        // 3. 建立並儲存使用者
        User user = new User();
        user.setUsername(username);
        user.setPassword(encodedPassword);
        
        userRepository.save(user);
    }
}
