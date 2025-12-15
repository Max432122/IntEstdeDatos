package com.utez.Integradora.model;

import com.utez.Integradora.service.Queue.ArrayQueue;


public class Book {
    private Long id;
    private String title;
    private String author;
    private String category;
    private int totalCopies;
    private int availableCopies;
    private boolean active;
    private ArrayQueue<Long> waitlist;


    public Book(Long id, String title, String author, String category, int totalCopies) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.category = category;
        this.totalCopies = totalCopies;
        this.availableCopies = totalCopies;
        this.active = true;
        this.waitlist = new ArrayQueue<>(50);
    }


    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getCategory() { return category; }
    public int getAvailableCopies() { return availableCopies; }
    public void setAvailableCopies(int availableCopies) { this.availableCopies = availableCopies; }
    public boolean isActive() { return active; }
    public ArrayQueue<Long> getWaitlist() { return waitlist; }
}
