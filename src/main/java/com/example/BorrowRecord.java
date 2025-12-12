package com.example;

import java.time.LocalDate;

// ====================================================
// BORROW RECORD - Tracks who borrowed which book and when
// ====================================================
public class BorrowRecord {
    private String bookId;
    private String userId;
    private LocalDate borrowDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private boolean returned;
    
    // Constructor
    public BorrowRecord(String bookId, String userId, LocalDate borrowDate, LocalDate dueDate) {
        this.bookId = bookId;
        this.userId = userId;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
        this.returned = false;
        this.returnDate = null;
    }
    
    // Getters
    public String getBookId() {
        return bookId;
    }
    
    public String getUserId() {
        return userId;
    }
    
    public LocalDate getBorrowDate() {
        return borrowDate;
    }
    
    public LocalDate getDueDate() {
        return dueDate;
    }
    
    public LocalDate getReturnDate() {
        return returnDate;
    }
    
    public boolean isReturned() {
        return returned;
    }
    
    // Mark as returned
    public void markReturned(LocalDate returnDate) {
        this.returnDate = returnDate;
        this.returned = true;
    }
    
    // Check if overdue
    public boolean isOverdue() {
        if (returned) {
            return returnDate.isAfter(dueDate);
        }
        return LocalDate.now().isAfter(dueDate);
    }
    
    // Get days late
    public int getDaysLate() {
        LocalDate checkDate = returned ? returnDate : LocalDate.now();
        if (checkDate.isAfter(dueDate)) {
            return (int) (checkDate.toEpochDay() - dueDate.toEpochDay());
        }
        return 0;
    }
}

