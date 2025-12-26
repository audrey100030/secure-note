/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.secure_note.controller;

import com.example.secure_note.model.Note;
import com.example.secure_note.repository.NoteRepository;
import jakarta.validation.Valid; 
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult; 
import org.springframework.web.bind.annotation.*;

@Controller
public class NoteController {

    private final NoteRepository noteRepository;

    public NoteController(NoteRepository noteRepository) {
        this.noteRepository = noteRepository;
    }

    // 1. 顯示筆記頁面
    @GetMapping("/notes")
    public String showNotes(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String currentUsername = auth.getName();

        model.addAttribute("notes", noteRepository.findByUsername(currentUsername));
        
        model.addAttribute("note", new Note()); 
        
        return "notes";
    }

    // 2. 新增筆記的功能
    @PostMapping("/notes")
    public String addNote(
            @ModelAttribute @Valid Note note, 
            BindingResult result,             
            Model model
    ) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String currentUsername = auth.getName();

        // 如果有錯誤 (例如空白、字數太多)
        if (result.hasErrors()) {
            // 重新把舊的筆記撈出來顯示
            model.addAttribute("notes", noteRepository.findByUsername(currentUsername));
            return "notes"; // 停留在同一頁，顯示錯誤
        }

        // 沒錯誤，才存檔
        note.setUsername(currentUsername);
        noteRepository.save(note);
        
        return "redirect:/notes";
    }
}
