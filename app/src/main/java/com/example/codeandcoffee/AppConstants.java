package com.example.codeandcoffee;

/**
 * Centralized constants for the Code and Coffee app.
 * Prevents duplication of magic strings across the codebase.
 */
public final class AppConstants {
    
    // SharedPreferences
    public static final String PREFS_NAME = "prefs";
    public static final String KEY_DARK_MODE = "dark_mode";
    public static final String KEY_NOTIFICATIONS = "notifications_enabled";
    
    // Prevent instantiation
    private AppConstants() {
        throw new AssertionError("Cannot instantiate utility class");
    }
}
