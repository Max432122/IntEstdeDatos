package com.utez.Integradora.controller;

import com.utez.Integradora.dto.UserDTO;
import com.utez.Integradora.service.LibraryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private LibraryService service;

    @PostMapping
    public ResponseEntity<?> createUser(@RequestBody UserDTO dto) {
        if (dto.getName() == null || dto.getName().isBlank()) {
            return ResponseEntity.badRequest().body("El nombre es obligatorio");
        }
        return ResponseEntity.ok(service.createUser(dto.getName(), dto.getEmail()));
    }

    @GetMapping
    public ResponseEntity<?> getAllUsers() {
        return ResponseEntity.ok(service.getAllUsers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getUserById(@PathVariable Long id) {
        Object user = service.getUserById(id);
        if (user == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(user);
    }
}

