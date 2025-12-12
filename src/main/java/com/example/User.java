package com.example;

// ====================================================
// USER CLASS - Implements Observer Pattern
// Users get notified when their reserved books are available
// Uses simple ARRAYS to store data
// ====================================================
public class User implements Observer {
    private String userId;
    private String name;
    private String email;
    private String contactNumber;
    private MembershipType membershipType;
    private FineStrategy fineStrategy;  // STRATEGY PATTERN
    
    // Arrays for storing data
    private String[] borrowedBookIds;  // Current borrowed books
    private int borrowedCount;
    
    private String[] borrowHistory;  // All books ever borrowed
    private int historyCount;
    
    private String[] notifications;  // OBSERVER PATTERN - messages
    private int notificationCount;
    
    // Maximum sizes
    private static final int MAX_BORROWED = 10;
    private static final int MAX_HISTORY = 100;
    private static final int MAX_NOTIFICATIONS = 50;
    
    // Constructor
    public User(String userId, String name, String email, String contactNumber, MembershipType type) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.contactNumber = contactNumber;
        this.membershipType = type;
        
        // Create arrays
        this.borrowedBookIds = new String[MAX_BORROWED];
        this.borrowedCount = 0;
        
        this.borrowHistory = new String[MAX_HISTORY];
        this.historyCount = 0;
        
        this.notifications = new String[MAX_NOTIFICATIONS];
        this.notificationCount = 0;
        
        // Set fine strategy based on membership type (STRATEGY PATTERN)
        setFineStrategy(type);
    }
    
    // Set the fine strategy based on membership type
    private void setFineStrategy(MembershipType type) {
        switch (type) {
            case STUDENT:
                this.fineStrategy = new StudentFineStrategy();
                break;
            case FACULTY:
                this.fineStrategy = new FacultyFineStrategy();
                break;
            case GUEST:
                this.fineStrategy = new GuestFineStrategy();
                break;
        }
    }
    
    // OBSERVER PATTERN - Receive notification
    @Override
    public void update(String message) {
        if (notificationCount < MAX_NOTIFICATIONS) {
            notifications[notificationCount] = message;
            notificationCount++;
        }
        System.out.println("\n*** NOTIFICATION for " + name + ": " + message + " ***\n");
    }
    
    // Getters
    public String getUserId() {
        return userId;
    }
    
    public String getName() {
        return name;
    }
    
    public String getEmail() {
        return email;
    }
    
    public String getContactNumber() {
        return contactNumber;
    }
    
    public MembershipType getMembershipType() {
        return membershipType;
    }
    
    public FineStrategy getFineStrategy() {
        return fineStrategy;
    }
    
    public String[] getBorrowedBookIds() {
        return borrowedBookIds;
    }
    
    public int getBorrowedCount() {
        return borrowedCount;
    }
    
    public String[] getBorrowHistory() {
        return borrowHistory;
    }
    
    public String[] getNotifications() {
        return notifications;
    }
    
    public int getNotificationCount() {
        return notificationCount;
    }
    
    // Setters
    public void setName(String name) {
        this.name = name;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }
    
    // Book management methods
    public void borrowBook(String bookId) {
        if (borrowedCount < MAX_BORROWED) {
            borrowedBookIds[borrowedCount] = bookId;
            borrowedCount++;
        }
        if (historyCount < MAX_HISTORY) {
            borrowHistory[historyCount] = bookId;
            historyCount++;
        }
    }
    
    public void returnBook(String bookId) {
        // Find and remove the book from borrowed list
        for (int i = 0; i < borrowedCount; i++) {
            if (borrowedBookIds[i].equals(bookId)) {
                // Shift all books after this one to the left
                for (int j = i; j < borrowedCount - 1; j++) {
                    borrowedBookIds[j] = borrowedBookIds[j + 1];
                }
                borrowedBookIds[borrowedCount - 1] = null;
                borrowedCount--;
                return;
            }
        }
    }
    
    public boolean canBorrowMore() {
        return borrowedCount < fineStrategy.getBorrowingLimit();
    }
    
    public int getCurrentBorrowCount() {
        return borrowedCount;
    }
    
    // Display user info
    public void displayInfo() {
        System.out.println("| " + padRight(userId, 8) + " | " + 
                          padRight(name, 15) + " | " + 
                          padRight(email, 20) + " | " + 
                          padRight(membershipType.toString(), 10) + " | " + 
                          padRight(String.valueOf(borrowedCount), 8) + " |");
    }
    
    // Helper method to pad strings
    private String padRight(String text, int length) {
        if (text.length() > length) {
            return text.substring(0, length);
        }
        return String.format("%-" + length + "s", text);
    }
}
