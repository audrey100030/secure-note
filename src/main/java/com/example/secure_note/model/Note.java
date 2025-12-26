/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.secure_note.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank; 
import jakarta.validation.constraints.Size;     

@Entity
@Table(name = "notes")
public class Note {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 設定驗證規則：不能空白，最多 50 字
    @Column(nullable = false)
    @NotBlank(message = "筆記內容不能為空！")
    @Size(max = 50, message = "筆記內容不能超過 50 個字！")
    private String content;

    private String username;

    // --- Getters & Setters (保持原樣) ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
}