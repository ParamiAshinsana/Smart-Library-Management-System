package com.example;

// ====================================================
// STRATEGY PATTERN - Interface for Fine Calculation
// Different users pay different fines per day
// ====================================================
public interface FineStrategy {
    int calculateFine(int daysLate);
    int getFinePerDay();
    int getBorrowingDays();  // How many days they can borrow
    int getBorrowingLimit();  // Max books they can borrow
}

