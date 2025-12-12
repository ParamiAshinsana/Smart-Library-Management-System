package com.example;

import java.util.Scanner;

// ====================================================
// SMART LIBRARY MANAGEMENT SYSTEM
// Design Patterns Used:
// 1. State Pattern - Book availability states
// 2. Strategy Pattern - Fine calculation
// 3. Observer Pattern - Notifications
// Uses simple ARRAYS to store data
// ====================================================
public class Main {
    private static Library library;
    private static Scanner scanner;
    
    public static void main(String[] args) {
        library = new Library();
        scanner = new Scanner(System.in);
        
        System.out.println("\n");
        System.out.println("========================================================");
        System.out.println("      SMART LIBRARY MANAGEMENT SYSTEM (SLMS)           ");
        System.out.println("========================================================");
        System.out.println("        Welcome to University Library System            ");
        System.out.println("========================================================");
        
        boolean running = true;
        while (running) {
            showMainMenu();
            int choice = getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1:
                    bookManagementMenu();
                    break;
                case 2:
                    userManagementMenu();
                    break;
                case 3:
                    borrowingReturningMenu();
                    break;
                case 4:
                    reservationsMenu();
                    break;
                case 5:
                    reportsMenu();
                    break;
                case 6:
                    running = false;
                    System.out.println("\nThank you for using SLMS. Goodbye!");
                    break;
                default:
                    System.out.println("\nInvalid choice! Please try again.");
            }
        }
        scanner.close();
    }
    
    // ==================== MAIN MENU ====================
    private static void showMainMenu() {
        System.out.println("\n");
        System.out.println("--------------------------------------------------------");
        System.out.println("                    MAIN MENU                           ");
        System.out.println("--------------------------------------------------------");
        System.out.println("  1. Book Management");
        System.out.println("  2. User Management");
        System.out.println("  3. Borrowing and Returning");
        System.out.println("  4. Reservations");
        System.out.println("  5. Reports");
        System.out.println("  6. Exit");
        System.out.println("--------------------------------------------------------");
    }
    
    // ==================== BOOK MANAGEMENT ====================
    private static void bookManagementMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n");
            System.out.println("--------------------------------------------------------");
            System.out.println("                 BOOK MANAGEMENT                        ");
            System.out.println("--------------------------------------------------------");
            System.out.println("  1. View All Books");
            System.out.println("  2. Add New Book");
            System.out.println("  3. Update Book");
            System.out.println("  4. Remove Book");
            System.out.println("  5. Search Book");
            System.out.println("  6. Back to Main Menu");
            System.out.println("--------------------------------------------------------");
            
            int choice = getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1:
                    library.displayAllBooks();
                    break;
                case 2:
                    addNewBook();
                    break;
                case 3:
                    updateBook();
                    break;
                case 4:
                    removeBook();
                    break;
                case 5:
                    searchBook();
                    break;
                case 6:
                    back = true;
                    break;
                default:
                    System.out.println("\nInvalid choice!");
            }
        }
    }
    
    private static void addNewBook() {
        System.out.println("\n--- Add New Book ---");
        String bookId = getStringInput("Enter Book ID: ");
        String title = getStringInput("Enter Title: ");
        String author = getStringInput("Enter Author: ");
        String category = getStringInput("Enter Category: ");
        String isbn = getStringInput("Enter ISBN: ");
        
        Book book = new Book(bookId, title, author, category, isbn);
        library.addBook(book);
        System.out.println("\nBook added successfully!");
    }
    
    private static void updateBook() {
        System.out.println("\n--- Update Book ---");
        library.displayAllBooks();
        String bookId = getStringInput("Enter Book ID to update: ");
        
        Book book = library.getBook(bookId);
        if (book == null) {
            System.out.println("Book not found!");
            return;
        }
        
        System.out.println("Current Title: " + book.getTitle());
        String title = getStringInput("Enter new Title (or press Enter to keep): ");
        if (!title.isEmpty()) {
            book.setTitle(title);
        }
        
        System.out.println("Current Author: " + book.getAuthor());
        String author = getStringInput("Enter new Author (or press Enter to keep): ");
        if (!author.isEmpty()) {
            book.setAuthor(author);
        }
        
        System.out.println("Current Category: " + book.getCategory());
        String category = getStringInput("Enter new Category (or press Enter to keep): ");
        if (!category.isEmpty()) {
            book.setCategory(category);
        }
        
        System.out.println("\nBook updated successfully!");
    }
    
    private static void removeBook() {
        System.out.println("\n--- Remove Book ---");
        library.displayAllBooks();
        String bookId = getStringInput("Enter Book ID to remove: ");
        
        if (library.getBook(bookId) == null) {
            System.out.println("Book not found!");
            return;
        }
        
        library.removeBook(bookId);
        System.out.println("\nBook removed successfully!");
    }
    
    private static void searchBook() {
        System.out.println("\n--- Search Book ---");
        String search = getStringInput("Enter Book ID or Title to search: ");
        
        System.out.println("\n--- Search Results ---");
        boolean found = false;
        
        // Loop through array using index
        Book[] books = library.getAllBooks();
        for (int i = 0; i < library.getBookCount(); i++) {
            Book book = books[i];
            if (book.getBookId().toLowerCase().contains(search.toLowerCase()) ||
                book.getTitle().toLowerCase().contains(search.toLowerCase())) {
                System.out.println("ID: " + book.getBookId());
                System.out.println("Title: " + book.getTitle());
                System.out.println("Author: " + book.getAuthor());
                System.out.println("Category: " + book.getCategory());
                System.out.println("Status: " + book.getStatus());
                System.out.println("------------------------");
                found = true;
            }
        }
        if (!found) {
            System.out.println("No books found!");
        }
    }
    
    // ==================== USER MANAGEMENT ====================
    private static void userManagementMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n");
            System.out.println("--------------------------------------------------------");
            System.out.println("                 USER MANAGEMENT                        ");
            System.out.println("--------------------------------------------------------");
            System.out.println("  1. View All Users");
            System.out.println("  2. Add New User");
            System.out.println("  3. Update User");
            System.out.println("  4. Remove User");
            System.out.println("  5. View User Details");
            System.out.println("  6. Back to Main Menu");
            System.out.println("--------------------------------------------------------");
            
            int choice = getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1:
                    library.displayAllUsers();
                    break;
                case 2:
                    addNewUser();
                    break;
                case 3:
                    updateUser();
                    break;
                case 4:
                    removeUser();
                    break;
                case 5:
                    viewUserDetails();
                    break;
                case 6:
                    back = true;
                    break;
                default:
                    System.out.println("\nInvalid choice!");
            }
        }
    }
    
    private static void addNewUser() {
        System.out.println("\n--- Add New User ---");
        String userId = getStringInput("Enter User ID: ");
        String name = getStringInput("Enter Name: ");
        String email = getStringInput("Enter Email: ");
        String contact = getStringInput("Enter Contact Number: ");
        
        System.out.println("Select Membership Type:");
        System.out.println("  1. Student");
        System.out.println("  2. Faculty");
        System.out.println("  3. Guest");
        int typeChoice = getIntInput("Enter choice: ");
        
        MembershipType type;
        switch (typeChoice) {
            case 1:
                type = MembershipType.STUDENT;
                break;
            case 2:
                type = MembershipType.FACULTY;
                break;
            case 3:
                type = MembershipType.GUEST;
                break;
            default:
                System.out.println("Invalid choice! Setting as Guest.");
                type = MembershipType.GUEST;
        }
        
        User user = new User(userId, name, email, contact, type);
        library.addUser(user);
        System.out.println("\nUser added successfully!");
        System.out.println("Borrowing Limit: " + user.getFineStrategy().getBorrowingLimit() + " books");
        System.out.println("Borrowing Days: " + user.getFineStrategy().getBorrowingDays() + " days");
        System.out.println("Fine per Day: LKR " + user.getFineStrategy().getFinePerDay());
    }
    
    private static void updateUser() {
        System.out.println("\n--- Update User ---");
        library.displayAllUsers();
        String userId = getStringInput("Enter User ID to update: ");
        
        User user = library.getUser(userId);
        if (user == null) {
            System.out.println("User not found!");
            return;
        }
        
        System.out.println("Current Name: " + user.getName());
        String name = getStringInput("Enter new Name (or press Enter to keep): ");
        if (!name.isEmpty()) {
            user.setName(name);
        }
        
        System.out.println("Current Email: " + user.getEmail());
        String email = getStringInput("Enter new Email (or press Enter to keep): ");
        if (!email.isEmpty()) {
            user.setEmail(email);
        }
        
        System.out.println("Current Contact: " + user.getContactNumber());
        String contact = getStringInput("Enter new Contact (or press Enter to keep): ");
        if (!contact.isEmpty()) {
            user.setContactNumber(contact);
        }
        
        System.out.println("\nUser updated successfully!");
    }
    
    private static void removeUser() {
        System.out.println("\n--- Remove User ---");
        library.displayAllUsers();
        String userId = getStringInput("Enter User ID to remove: ");
        
        if (library.getUser(userId) == null) {
            System.out.println("User not found!");
            return;
        }
        
        library.removeUser(userId);
        System.out.println("\nUser removed successfully!");
    }
    
    private static void viewUserDetails() {
        System.out.println("\n--- User Details ---");
        String userId = getStringInput("Enter User ID: ");
        
        User user = library.getUser(userId);
        if (user == null) {
            System.out.println("User not found!");
            return;
        }
        
        System.out.println("\n------------------------");
        System.out.println("User ID: " + user.getUserId());
        System.out.println("Name: " + user.getName());
        System.out.println("Email: " + user.getEmail());
        System.out.println("Contact: " + user.getContactNumber());
        System.out.println("Membership: " + user.getMembershipType());
        System.out.println("------------------------");
        System.out.println("Borrowing Limit: " + user.getFineStrategy().getBorrowingLimit() + " books");
        System.out.println("Borrowing Days: " + user.getFineStrategy().getBorrowingDays() + " days");
        System.out.println("Fine per Day: LKR " + user.getFineStrategy().getFinePerDay());
        System.out.println("Currently Borrowed: " + user.getCurrentBorrowCount() + " books");
        System.out.println("------------------------");
        
        // Show notifications using array
        if (user.getNotificationCount() > 0) {
            System.out.println("\nNotifications:");
            String[] notifications = user.getNotifications();
            for (int i = 0; i < user.getNotificationCount(); i++) {
                System.out.println("  - " + notifications[i]);
            }
        }
    }
    
    // ==================== BORROWING AND RETURNING ====================
    private static void borrowingReturningMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n");
            System.out.println("--------------------------------------------------------");
            System.out.println("              BORROWING AND RETURNING                   ");
            System.out.println("--------------------------------------------------------");
            System.out.println("  1. Borrow a Book");
            System.out.println("  2. Return a Book");
            System.out.println("  3. View Available Books");
            System.out.println("  4. View User's Borrowed Books");
            System.out.println("  5. Back to Main Menu");
            System.out.println("--------------------------------------------------------");
            
            int choice = getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1:
                    borrowBook();
                    break;
                case 2:
                    returnBook();
                    break;
                case 3:
                    viewAvailableBooks();
                    break;
                case 4:
                    viewUserBorrowedBooks();
                    break;
                case 5:
                    back = true;
                    break;
                default:
                    System.out.println("\nInvalid choice!");
            }
        }
    }
    
    private static void borrowBook() {
        System.out.println("\n--- Borrow a Book ---");
        viewAvailableBooks();
        
        String userId = getStringInput("Enter User ID: ");
        String bookId = getStringInput("Enter Book ID to borrow: ");
        
        String result = library.borrowBook(userId, bookId);
        System.out.println("\n" + result);
    }
    
    private static void returnBook() {
        System.out.println("\n--- Return a Book ---");
        String userId = getStringInput("Enter User ID: ");
        
        User user = library.getUser(userId);
        if (user == null) {
            System.out.println("User not found!");
            return;
        }
        
        // Check if user has borrowed books using count
        if (user.getCurrentBorrowCount() == 0) {
            System.out.println("This user has no borrowed books!");
            return;
        }
        
        System.out.println("\nBorrowed Books:");
        String[] borrowedBooks = user.getBorrowedBookIds();
        for (int i = 0; i < user.getBorrowedCount(); i++) {
            String bookId = borrowedBooks[i];
            Book book = library.getBook(bookId);
            if (book != null) {
                System.out.println("  " + bookId + " - " + book.getTitle());
            }
        }
        
        String bookId = getStringInput("Enter Book ID to return: ");
        String result = library.returnBook(userId, bookId);
        System.out.println("\n" + result);
    }
    
    private static void viewAvailableBooks() {
        System.out.println("\n--- Available Books ---");
        System.out.println("+----------+----------------------+-----------------+");
        System.out.println("| Book ID  | Title                | Author          |");
        System.out.println("+----------+----------------------+-----------------+");
        
        // Loop through array using index
        Book[] books = library.getAllBooks();
        for (int i = 0; i < library.getBookCount(); i++) {
            Book book = books[i];
            if (book.getStatus().equals("Available")) {
                System.out.println("| " + padRight(book.getBookId(), 8) + " | " + 
                                  padRight(book.getTitle(), 20) + " | " + 
                                  padRight(book.getAuthor(), 15) + " |");
            }
        }
        System.out.println("+----------+----------------------+-----------------+");
    }
    
    private static void viewUserBorrowedBooks() {
        System.out.println("\n--- View Borrowed Books ---");
        String userId = getStringInput("Enter User ID: ");
        
        User user = library.getUser(userId);
        if (user == null) {
            System.out.println("User not found!");
            return;
        }
        
        // Check if user has borrowed books using count
        if (user.getCurrentBorrowCount() == 0) {
            System.out.println("This user has no borrowed books!");
            return;
        }
        
        System.out.println("\nBorrowed Books for " + user.getName() + ":");
        System.out.println("+----------+----------------------+-----------------+");
        
        String[] borrowedBooks = user.getBorrowedBookIds();
        for (int i = 0; i < user.getBorrowedCount(); i++) {
            String bookId = borrowedBooks[i];
            Book book = library.getBook(bookId);
            if (book != null) {
                System.out.println("| " + padRight(bookId, 8) + " | " + 
                                  padRight(book.getTitle(), 20) + " | " + 
                                  padRight(book.getAuthor(), 15) + " |");
            }
        }
        System.out.println("+----------+----------------------+-----------------+");
    }
    
    // ==================== RESERVATIONS ====================
    private static void reservationsMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n");
            System.out.println("--------------------------------------------------------");
            System.out.println("                   RESERVATIONS                         ");
            System.out.println("--------------------------------------------------------");
            System.out.println("  1. Reserve a Book");
            System.out.println("  2. Cancel Reservation");
            System.out.println("  3. View Reserved Books");
            System.out.println("  4. Back to Main Menu");
            System.out.println("--------------------------------------------------------");
            
            int choice = getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1:
                    reserveBook();
                    break;
                case 2:
                    cancelReservation();
                    break;
                case 3:
                    viewReservedBooks();
                    break;
                case 4:
                    back = true;
                    break;
                default:
                    System.out.println("\nInvalid choice!");
            }
        }
    }
    
    private static void reserveBook() {
        System.out.println("\n--- Reserve a Book ---");
        System.out.println("(You can only reserve books that are currently borrowed)");
        
        // Show borrowed books using array
        System.out.println("\nCurrently Borrowed Books:");
        System.out.println("+----------+----------------------+-----------------+");
        
        Book[] books = library.getAllBooks();
        for (int i = 0; i < library.getBookCount(); i++) {
            Book book = books[i];
            if (book.getStatus().equals("Borrowed") && book.getReservedByUserId() == null) {
                System.out.println("| " + padRight(book.getBookId(), 8) + " | " + 
                                  padRight(book.getTitle(), 20) + " | " + 
                                  padRight(book.getAuthor(), 15) + " |");
            }
        }
        System.out.println("+----------+----------------------+-----------------+");
        
        String userId = getStringInput("Enter your User ID: ");
        String bookId = getStringInput("Enter Book ID to reserve: ");
        
        String result = library.reserveBook(userId, bookId);
        System.out.println("\n" + result);
    }
    
    private static void cancelReservation() {
        System.out.println("\n--- Cancel Reservation ---");
        String userId = getStringInput("Enter your User ID: ");
        String bookId = getStringInput("Enter Book ID to cancel reservation: ");
        
        String result = library.cancelReservation(userId, bookId);
        System.out.println("\n" + result);
    }
    
    private static void viewReservedBooks() {
        System.out.println("\n--- Reserved Books ---");
        System.out.println("+----------+----------------------+-------------+");
        System.out.println("| Book ID  | Title                | Reserved By |");
        System.out.println("+----------+----------------------+-------------+");
        
        boolean found = false;
        Book[] books = library.getAllBooks();
        for (int i = 0; i < library.getBookCount(); i++) {
            Book book = books[i];
            if (book.getReservedByUserId() != null) {
                System.out.println("| " + padRight(book.getBookId(), 8) + " | " + 
                                  padRight(book.getTitle(), 20) + " | " + 
                                  padRight(book.getReservedByUserId(), 11) + " |");
                found = true;
            }
        }
        
        if (!found) {
            System.out.println("|           No reservations found             |");
        }
        System.out.println("+----------+----------------------+-------------+");
    }
    
    // ==================== REPORTS ====================
    private static void reportsMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n");
            System.out.println("--------------------------------------------------------");
            System.out.println("                     REPORTS                            ");
            System.out.println("--------------------------------------------------------");
            System.out.println("  1. Most Borrowed Books");
            System.out.println("  2. Active Borrowers");
            System.out.println("  3. Overdue Books");
            System.out.println("  4. All Books Summary");
            System.out.println("  5. All Users Summary");
            System.out.println("  6. Back to Main Menu");
            System.out.println("--------------------------------------------------------");
            
            int choice = getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1:
                    library.printMostBorrowedBooks();
                    break;
                case 2:
                    library.printActiveBorrowers();
                    break;
                case 3:
                    library.printOverdueBooks();
                    break;
                case 4:
                    library.displayAllBooks();
                    break;
                case 5:
                    library.displayAllUsers();
                    break;
                case 6:
                    back = true;
                    break;
                default:
                    System.out.println("\nInvalid choice!");
            }
        }
    }
    
    // ==================== HELPER METHODS ====================
    private static String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }
    
    private static int getIntInput(String prompt) {
        System.out.print(prompt);
        try {
            int value = Integer.parseInt(scanner.nextLine().trim());
            return value;
        } catch (NumberFormatException e) {
            return -1;
        }
    }
    
    private static String padRight(String text, int length) {
        if (text.length() > length) {
            return text.substring(0, length);
        }
        return String.format("%-" + length + "s", text);
    }
}
