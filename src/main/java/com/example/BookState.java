package com.example;

// ====================================================
// STATE PATTERN - Interface for Book States
// This pattern helps manage book availability states
// ====================================================
public interface BookState {
    String getStateName();
    boolean canBorrow();
    boolean canReserve();
}

