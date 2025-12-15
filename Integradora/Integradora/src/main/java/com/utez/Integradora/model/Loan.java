package com.utez.Integradora.model;

public class Loan {
    private Long id;
    private Long userId;
    private Long bookId;
    private String status;

    public Loan(Long id, Long userId, Long bookId) {
        this.id = id;
        this.userId = userId;
        this.bookId = bookId;
        this.status = "ACTIVE";
    }

    public Long getId() { return id; }
    public Long getUserId() { return userId; }
    public Long getBookId() { return bookId; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}

