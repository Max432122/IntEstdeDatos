package com.utez.Integradora.controller;

import com.utez.Integradora.dto.BookDTO;
import com.utez.Integradora.service.LibraryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/books")
public class BookController {

    @Autowired
    private LibraryService service;

    @PostMapping
    public ResponseEntity<?> createBook(@RequestBody BookDTO dto) {
        if (dto.getTitle() == null || dto.getTitle().isBlank()) {
            return ResponseEntity.badRequest().body("El titulo es obligatorio");
        }
        if (dto.getTotalCopies() <= 0) {
            return ResponseEntity.badRequest().body("El numero de copias debe ser mayor a 0");
        }
        return ResponseEntity.ok(service.createBook(
                dto.getTitle(),
                dto.getAuthor(),
                dto.getCategory(),
                dto.getTotalCopies()
        ));
    }

    @GetMapping
    public ResponseEntity<?> getAllBooks() {
        return ResponseEntity.ok(service.getAllBooks());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getBookById(@PathVariable Long id) {
        Object book = service.getBookById(id);
        if (book == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(book);
    }
}
