/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.secure_note.controller;

import com.example.secure_note.repository.NoteRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AdminController {

    private final NoteRepository noteRepository;

    public AdminController(NoteRepository noteRepository) {
        this.noteRepository = noteRepository;
    }

    @GetMapping("/admin")
    public String adminPage(Model model) {
        // FindAll 代表「找出所有人的筆記」
        model.addAttribute("allNotes", noteRepository.findAll());
        return "admin";
    }
}
