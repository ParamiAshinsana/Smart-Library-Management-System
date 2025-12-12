package com.example;

// ====================================================
// OBSERVER PATTERN - Interface for Notifications
// Users can receive notifications about their reservations
// ====================================================
public interface Observer {
    void update(String message);
}

