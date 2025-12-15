package com.utez.Integradora.controller;

import com.utez.Integradora.service.LibraryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/history")
public class HistoryController {

    @Autowired
    private LibraryService service;

    @PostMapping("/undo")
    public ResponseEntity<?> undo() {
        String result = service.undo();
        if (result == null) {
            return ResponseEntity.badRequest().body("No hay acciones para deshacer");
        }
        return ResponseEntity.ok(result);
    }
}

