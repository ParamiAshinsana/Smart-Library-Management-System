package com.example;

// STRATEGY PATTERN - Faculty Fine Calculation
// Faculty: LKR 20/day, 30 days borrowing, max 5 books
public class FacultyFineStrategy implements FineStrategy {
    
    @Override
    public int calculateFine(int daysLate) {
        return daysLate * 20;  // LKR 20 per day
    }
    
    @Override
    public int getFinePerDay() {
        return 20;
    }
    
    @Override
    public int getBorrowingDays() {
        return 30;  // 30 days for faculty
    }
    
    @Override
    public int getBorrowingLimit() {
        return 5;  // Max 5 books
    }
}

