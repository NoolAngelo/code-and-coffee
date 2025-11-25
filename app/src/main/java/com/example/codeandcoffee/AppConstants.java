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
    
    // Pricing (in dollars)
    public static final double PRICE_SMALL = 3.33;
    public static final double PRICE_MEDIUM = 3.83;
    public static final double PRICE_LARGE = 4.33;
    public static final double PRICE_EXTRA_LARGE = 4.83;
    public static final double TOPPING_PRICE = 0.50;
    
    // Prevent instantiation
    private AppConstants() {
        throw new AssertionError("Cannot instantiate utility class");
    }
}
