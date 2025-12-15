package com.utez.Integradora.controller;

import com.utez.Integradora.dto.LoanDTO;
import com.utez.Integradora.service.LibraryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/loans")
public class LoanController {

    @Autowired
    private LibraryService service;

    @PostMapping
    public ResponseEntity<?> createLoan(@RequestBody LoanDTO dto) {
        if (dto.getUserId() == null || dto.getBookId() == null) {
            return ResponseEntity.badRequest().body("userId y bookId son obligatorios");
        }
        Object result = service.createLoan(dto.getUserId(), dto.getBookId());
        if (result == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(result);
    }

    @PostMapping("/{id}/return")
    public ResponseEntity<?> returnLoan(@PathVariable Long id) {
        String result = service.returnLoan(id);
        if (result == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(result);
    }

    @GetMapping("/active")
    public ResponseEntity<?> getActiveLoans() {
        return ResponseEntity.ok(service.getActiveLoans());
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getLoansByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(service.getLoansByUser(userId));
    }
}

