package com.example;

import java.time.LocalDate;

// ====================================================
// LIBRARY CLASS - Main class that manages everything
// Uses simple ARRAYS to store data (easier to understand)
// ====================================================
public class Library {
    // Simple arrays to store data
    private Book[] books;
    private User[] users;
    private BorrowRecord[] borrowRecords;
    
    // Counters to track how many items in each array
    private int bookCount;
    private int userCount;
    private int recordCount;
    
    // Maximum sizes
    private static final int MAX_BOOKS = 100;
    private static final int MAX_USERS = 50;
    private static final int MAX_RECORDS = 200;
    
    // Constructor
    public Library() {
        // Create arrays with fixed sizes
        books = new Book[MAX_BOOKS];
        users = new User[MAX_USERS];
        borrowRecords = new BorrowRecord[MAX_RECORDS];
        
        // Start with 0 items
        bookCount = 0;
        userCount = 0;
        recordCount = 0;
        
        // Add some sample data
        addSampleData();
    }
    
    // Add sample books and users
    private void addSampleData() {
        // Sample Books
        addBook(new Book("B001", "Java Programming", "James Gosling", "Programming", "978-0001"));
        addBook(new Book("B002", "Python Basics", "Guido Rossum", "Programming", "978-0002"));
        addBook(new Book("B003", "Data Structures", "Thomas Cormen", "Computer Science", "978-0003"));
        addBook(new Book("B004", "Web Development", "Jon Duckett", "Web", "978-0004"));
        addBook(new Book("B005", "Database Systems", "Abraham Silber", "Database", "978-0005"));
        
        // Sample Users
        addUser(new User("U001", "John Student", "john@email.com", "0771234567", MembershipType.STUDENT));
        addUser(new User("U002", "Dr. Smith", "smith@email.com", "0779876543", MembershipType.FACULTY));
        addUser(new User("U003", "Guest User", "guest@email.com", "0775555555", MembershipType.GUEST));
    }
    
    // ==================== BOOK MANAGEMENT ====================
    
    // Add a book to the array
    public void addBook(Book book) {
        if (bookCount < MAX_BOOKS) {
            books[bookCount] = book;
            bookCount++;
        } else {
            System.out.println("Error: Cannot add more books. Library is full!");
        }
    }
    
    // Find a book by ID
    public Book getBook(String bookId) {
        for (int i = 0; i < bookCount; i++) {
            if (books[i].getBookId().equals(bookId)) {
                return books[i];
            }
        }
        return null;  // Book not found
    }
    
    // Remove a book by ID
    public void removeBook(String bookId) {
        for (int i = 0; i < bookCount; i++) {
            if (books[i].getBookId().equals(bookId)) {
                // Shift all books after this one to the left
                for (int j = i; j < bookCount - 1; j++) {
                    books[j] = books[j + 1];
                }
                books[bookCount - 1] = null;
                bookCount--;
                return;
            }
        }
    }
    
    // Get all books array
    public Book[] getAllBooks() {
        return books;
    }
    
    // Get book count
    public int getBookCount() {
        return bookCount;
    }
    
    // ==================== USER MANAGEMENT ====================
    
    // Add a user to the array
    public void addUser(User user) {
        if (userCount < MAX_USERS) {
            users[userCount] = user;
            userCount++;
        } else {
            System.out.println("Error: Cannot add more users. System is full!");
        }
    }
    
    // Find a user by ID
    public User getUser(String userId) {
        for (int i = 0; i < userCount; i++) {
            if (users[i].getUserId().equals(userId)) {
                return users[i];
            }
        }
        return null;  // User not found
    }
    
    // Remove a user by ID
    public void removeUser(String userId) {
        for (int i = 0; i < userCount; i++) {
            if (users[i].getUserId().equals(userId)) {
                // Shift all users after this one to the left
                for (int j = i; j < userCount - 1; j++) {
                    users[j] = users[j + 1];
                }
                users[userCount - 1] = null;
                userCount--;
                return;
            }
        }
    }
    
    // Get all users array
    public User[] getAllUsers() {
        return users;
    }
    
    // Get user count
    public int getUserCount() {
        return userCount;
    }
    
    // ==================== BORROWING ====================
    
    public String borrowBook(String userId, String bookId) {
        User user = getUser(userId);
        Book book = getBook(bookId);
        
        // Check if user exists
        if (user == null) {
            return "Error: User not found!";
        }
        
        // Check if book exists
        if (book == null) {
            return "Error: Book not found!";
        }
        
        // Check if book can be borrowed (STATE PATTERN)
        if (!book.canBorrow()) {
            return "Error: Book is not available! Status: " + book.getStatus();
        }
        
        // Check borrowing limit (STRATEGY PATTERN)
        if (!user.canBorrowMore()) {
            return "Error: You have reached your borrowing limit! (Max: " + 
                   user.getFineStrategy().getBorrowingLimit() + " books)";
        }
        
        // Borrow the book
        LocalDate today = LocalDate.now();
        int borrowDays = user.getFineStrategy().getBorrowingDays();
        LocalDate dueDate = today.plusDays(borrowDays);
        
        // Create borrow record and add to array
        BorrowRecord record = new BorrowRecord(bookId, userId, today, dueDate);
        if (recordCount < MAX_RECORDS) {
            borrowRecords[recordCount] = record;
            recordCount++;
        }
        
        // Update book state (STATE PATTERN)
        book.setState(new BorrowedState());
        book.addToBorrowHistory(userId);
        
        // Update user
        user.borrowBook(bookId);
        
        return "Success! Book borrowed. Due date: " + dueDate + 
               " (" + borrowDays + " days)";
    }
    
    // ==================== RETURNING ====================
    
    public String returnBook(String userId, String bookId) {
        User user = getUser(userId);
        Book book = getBook(bookId);
        
        if (user == null) {
            return "Error: User not found!";
        }
        
        if (book == null) {
            return "Error: Book not found!";
        }
        
        // Find the borrow record
        BorrowRecord record = findActiveBorrowRecord(bookId, userId);
        if (record == null) {
            return "Error: No borrow record found for this book!";
        }
        
        // Mark as returned
        record.markReturned(LocalDate.now());
        user.returnBook(bookId);
        
        // Calculate fine if late (STRATEGY PATTERN)
        int daysLate = record.getDaysLate();
        int fine = user.getFineStrategy().calculateFine(daysLate);
        
        // Check if someone reserved this book (OBSERVER PATTERN)
        String reservedBy = book.getReservedByUserId();
        if (reservedBy != null) {
            User reservedUser = getUser(reservedBy);
            if (reservedUser != null) {
                // Notify the user who reserved (OBSERVER PATTERN)
                reservedUser.update("The book '" + book.getTitle() + "' is now available!");
                book.setState(new ReservedState());
            }
        } else {
            book.setState(new AvailableState());
        }
        
        if (daysLate > 0) {
            return "Book returned. You are " + daysLate + " days late. Fine: LKR " + fine;
        }
        return "Book returned on time. No fine!";
    }
    
    // Find active borrow record using loop
    private BorrowRecord findActiveBorrowRecord(String bookId, String userId) {
        for (int i = 0; i < recordCount; i++) {
            if (borrowRecords[i].getBookId().equals(bookId) && 
                borrowRecords[i].getUserId().equals(userId) && 
                !borrowRecords[i].isReturned()) {
                return borrowRecords[i];
            }
        }
        return null;
    }
    
    // ==================== RESERVATIONS ====================
    
    public String reserveBook(String userId, String bookId) {
        User user = getUser(userId);
        Book book = getBook(bookId);
        
        if (user == null) {
            return "Error: User not found!";
        }
        
        if (book == null) {
            return "Error: Book not found!";
        }
        
        // Check if book can be reserved (STATE PATTERN)
        if (!book.canReserve()) {
            if (book.getStatus().equals("Available")) {
                return "This book is available. You can borrow it directly!";
            }
            return "Error: This book cannot be reserved. Status: " + book.getStatus();
        }
        
        // Check if already reserved
        if (book.getReservedByUserId() != null) {
            return "Error: This book is already reserved by someone else!";
        }
        
        // Reserve the book
        book.setReservedByUserId(userId);
        
        return "Success! Book reserved. You will be notified when it's available.";
    }
    
    public String cancelReservation(String userId, String bookId) {
        Book book = getBook(bookId);
        
        if (book == null) {
            return "Error: Book not found!";
        }
        
        if (book.getReservedByUserId() == null || !book.getReservedByUserId().equals(userId)) {
            return "Error: You don't have a reservation for this book!";
        }
        
        book.setReservedByUserId(null);
        
        // If book was in Reserved state, change back to Borrowed
        if (book.getStatus().equals("Reserved")) {
            book.setState(new BorrowedState());
        }
        
        return "Reservation cancelled successfully!";
    }
    
    // ==================== REPORTS ====================
    
    // Get most borrowed books
    public void printMostBorrowedBooks() {
        System.out.println("\n+----------+----------------------+------------------+");
        System.out.println("| Book ID  | Title                | Times Borrowed   |");
        System.out.println("+----------+----------------------+------------------+");
        
        for (int i = 0; i < bookCount; i++) {
            int count = books[i].getBorrowHistoryCount();
            if (count > 0) {
                System.out.println("| " + padRight(books[i].getBookId(), 8) + " | " + 
                                  padRight(books[i].getTitle(), 20) + " | " + 
                                  padRight(String.valueOf(count), 16) + " |");
            }
        }
        System.out.println("+----------+----------------------+------------------+");
    }
    
    // Get active borrowers
    public void printActiveBorrowers() {
        System.out.println("\n+----------+-----------------+------------+--------------+");
        System.out.println("| User ID  | Name            | Type       | Books Borrowed|");
        System.out.println("+----------+-----------------+------------+--------------+");
        
        for (int i = 0; i < userCount; i++) {
            if (users[i].getCurrentBorrowCount() > 0) {
                System.out.println("| " + padRight(users[i].getUserId(), 8) + " | " + 
                                  padRight(users[i].getName(), 15) + " | " + 
                                  padRight(users[i].getMembershipType().toString(), 10) + " | " + 
                                  padRight(String.valueOf(users[i].getCurrentBorrowCount()), 13) + " |");
            }
        }
        System.out.println("+----------+-----------------+------------+--------------+");
    }
    
    // Get overdue books
    public void printOverdueBooks() {
        System.out.println("\n+----------+----------------------+----------+------------+------------+");
        System.out.println("| Book ID  | Title                | User ID  | Due Date   | Days Late  |");
        System.out.println("+----------+----------------------+----------+------------+------------+");
        
        for (int i = 0; i < recordCount; i++) {
            if (!borrowRecords[i].isReturned() && borrowRecords[i].isOverdue()) {
                Book book = getBook(borrowRecords[i].getBookId());
                System.out.println("| " + padRight(borrowRecords[i].getBookId(), 8) + " | " + 
                                  padRight(book.getTitle(), 20) + " | " + 
                                  padRight(borrowRecords[i].getUserId(), 8) + " | " + 
                                  padRight(borrowRecords[i].getDueDate().toString(), 10) + " | " + 
                                  padRight(String.valueOf(borrowRecords[i].getDaysLate()), 10) + " |");
            }
        }
        System.out.println("+----------+----------------------+----------+------------+------------+");
    }
    
    // Display all books
    public void displayAllBooks() {
        System.out.println("\n+----------+----------------------+-----------------+--------------+------------+");
        System.out.println("| Book ID  | Title                | Author          | Category     | Status     |");
        System.out.println("+----------+----------------------+-----------------+--------------+------------+");
        
        for (int i = 0; i < bookCount; i++) {
            books[i].displayInfo();
        }
        
        System.out.println("+----------+----------------------+-----------------+--------------+------------+");
    }
    
    // Display all users
    public void displayAllUsers() {
        System.out.println("\n+----------+-----------------+----------------------+------------+----------+");
        System.out.println("| User ID  | Name            | Email                | Type       | Borrowed |");
        System.out.println("+----------+-----------------+----------------------+------------+----------+");
        
        for (int i = 0; i < userCount; i++) {
            users[i].displayInfo();
        }
        
        System.out.println("+----------+-----------------+----------------------+------------+----------+");
    }
    
    // Helper method to pad strings
    private String padRight(String text, int length) {
        if (text.length() > length) {
            return text.substring(0, length);
        }
        return String.format("%-" + length + "s", text);
    }
}
