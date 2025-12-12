package com.example;

// STRATEGY PATTERN - Guest Fine Calculation
// Guests: LKR 100/day, 7 days borrowing, max 1 book
public class GuestFineStrategy implements FineStrategy {
    
    @Override
    public int calculateFine(int daysLate) {
        return daysLate * 100;  // LKR 100 per day
    }
    
    @Override
    public int getFinePerDay() {
        return 100;
    }
    
    @Override
    public int getBorrowingDays() {
        return 7;  // 7 days for guests
    }
    
    @Override
    public int getBorrowingLimit() {
        return 1;  // Max 1 book
    }
}

