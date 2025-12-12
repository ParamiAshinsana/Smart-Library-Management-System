package com.example;

// STRATEGY PATTERN - Student Fine Calculation
// Students: LKR 50/day, 14 days borrowing, max 3 books
public class StudentFineStrategy implements FineStrategy {
    
    @Override
    public int calculateFine(int daysLate) {
        return daysLate * 50;  // LKR 50 per day
    }
    
    @Override
    public int getFinePerDay() {
        return 50;
    }
    
    @Override
    public int getBorrowingDays() {
        return 14;  // 14 days for students
    }
    
    @Override
    public int getBorrowingLimit() {
        return 3;  // Max 3 books
    }
}

