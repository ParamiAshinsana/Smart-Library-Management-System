package com.example;

// STATE PATTERN - Reserved State
public class ReservedState implements BookState {
    
    @Override
    public String getStateName() {
        return "Reserved";
    }
    
    @Override
    public boolean canBorrow() {
        return false;  // Cannot borrow when reserved
    }
    
    @Override
    public boolean canReserve() {
        return false;  // Already reserved
    }
}

