package com.utez.Integradora.model;


public class HistoryAction {
    private String actionType;
    private Long userId;
    private Long bookId;
    private Long loanId;
    private Integer previousAvailableCopies;

    public HistoryAction(String actionType, Long userId, Long bookId, Long loanId, Integer prev) {
        this.actionType = actionType;
        this.userId = userId;
        this.bookId = bookId;
        this.loanId = loanId;
        this.previousAvailableCopies = prev;
    }

    public String getActionType() { return actionType; }
    public Long getUserId() { return userId; }
    public Long getBookId() { return bookId; }
    public Long getLoanId() { return loanId; }
    public Integer getPreviousAvailableCopies() { return previousAvailableCopies; }
}

