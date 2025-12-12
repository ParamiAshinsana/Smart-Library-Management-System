package com.example;

// STATE PATTERN - Borrowed State
public class BorrowedState implements BookState {
    
    @Override
    public String getStateName() {
        return "Borrowed";
    }
    
    @Override
    public boolean canBorrow() {
        return false;  // Cannot borrow when already borrowed
    }
    
    @Override
    public boolean canReserve() {
        return true;  // Can reserve when borrowed by someone
    }
}

