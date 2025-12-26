/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.secure_note.repository;

import com.example.secure_note.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

// 繼承 JpaRepository 後，直接擁有新增、刪除、修改、搜尋的功能
// 而且它會自動處理參數，防止 SQL 注入攻擊
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
}
