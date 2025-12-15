package com.utez.Integradora.controller;

import com.utez.Integradora.service.LibraryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reservations")
public class ReservationController {

    @Autowired
    private LibraryService service;

    @GetMapping("/book/{bookId}")
    public ResponseEntity<?> getWaitlist(@PathVariable Long bookId) {
        Object result = service.getWaitlistByBook(bookId);
        if (result == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(result);
    }

    @DeleteMapping
    public ResponseEntity<?> cancelReservation(
            @RequestParam Long userId,
            @RequestParam Long bookId
    ) {
        String result = service.cancelReservation(userId, bookId);
        if (result == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(result);
    }
}

