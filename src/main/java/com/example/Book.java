package com.example;

// ====================================================
// BOOK CLASS - Uses State Pattern for availability
// Uses simple ARRAYS to store data
// ====================================================
public class Book {
    private String bookId;
    private String title;
    private String author;
    private String category;
    private String isbn;
    private BookState state;  // STATE PATTERN - current state
    private String[] borrowHistory;  // Array to store who borrowed
    private int borrowHistoryCount;  // How many in the array
    private String reservedByUserId;  // Who reserved this book
    
    // Maximum history size
    private static final int MAX_HISTORY = 50;
    
    // Constructor
    public Book(String bookId, String title, String author, String category, String isbn) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.category = category;
        this.isbn = isbn;
        this.state = new AvailableState();  // Start as available
        this.borrowHistory = new String[MAX_HISTORY];
        this.borrowHistoryCount = 0;
        this.reservedByUserId = null;
    }
    
    // Getters
    public String getBookId() {
        return bookId;
    }
    
    public String getTitle() {
        return title;
    }
    
    public String getAuthor() {
        return author;
    }
    
    public String getCategory() {
        return category;
    }
    
    public String getIsbn() {
        return isbn;
    }
    
    public String getStatus() {
        return state.getStateName();
    }
    
    public String[] getBorrowHistory() {
        return borrowHistory;
    }
    
    public int getBorrowHistoryCount() {
        return borrowHistoryCount;
    }
    
    public String getReservedByUserId() {
        return reservedByUserId;
    }
    
    // Setters
    public void setTitle(String title) {
        this.title = title;
    }
    
    public void setAuthor(String author) {
        this.author = author;
    }
    
    public void setCategory(String category) {
        this.category = category;
    }
    
    public void setReservedByUserId(String userId) {
        this.reservedByUserId = userId;
    }
    
    // State Pattern Methods
    public void setState(BookState newState) {
        this.state = newState;
    }
    
    public boolean canBorrow() {
        return state.canBorrow();
    }
    
    public boolean canReserve() {
        return state.canReserve();
    }
    
    // Add to borrow history
    public void addToBorrowHistory(String userId) {
        if (borrowHistoryCount < MAX_HISTORY) {
            borrowHistory[borrowHistoryCount] = userId;
            borrowHistoryCount++;
        }
    }
    
    // Display book info
    public void displayInfo() {
        System.out.println("| " + padRight(bookId, 8) + " | " + 
                          padRight(title, 20) + " | " + 
                          padRight(author, 15) + " | " + 
                          padRight(category, 12) + " | " + 
                          padRight(state.getStateName(), 10) + " |");
    }
    
    // Helper method to pad strings
    private String padRight(String text, int length) {
        if (text.length() > length) {
            return text.substring(0, length);
        }
        return String.format("%-" + length + "s", text);
    }
}
