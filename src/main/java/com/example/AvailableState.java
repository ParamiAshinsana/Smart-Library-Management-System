package com.example;

// STATE PATTERN - Available State
public class AvailableState implements BookState {
    
    @Override
    public String getStateName() {
        return "Available";
    }
    
    @Override
    public boolean canBorrow() {
        return true;  // Can borrow when available
    }
    
    @Override
    public boolean canReserve() {
        return false;  // No need to reserve if available
    }
}

