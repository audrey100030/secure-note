/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.secure_note.controller;

import com.example.secure_note.service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController // 告訴 Spring 這是一個 API 入口
@RequestMapping("/api/auth") // 所有網址都會以 /api/auth 開頭
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    // 接收 POST 請求來註冊
    // 用法：傳送 username 和 password 參數
    @PostMapping("/register")
    public String register(@RequestParam String username, @RequestParam String password) {
        userService.registerUser(username, password);
        return "註冊成功！你的密碼已經被加密保護了。";
    }
}
