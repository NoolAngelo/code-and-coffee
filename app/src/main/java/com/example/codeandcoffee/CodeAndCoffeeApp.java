package com.example.codeandcoffee;

import android.app.Application;
import android.content.SharedPreferences;

import androidx.appcompat.app.AppCompatDelegate;

/**
 * Application class for Code and Coffee app.
 * Handles app-wide initialization including theme preferences.
 */
public class CodeAndCoffeeApp extends Application {

    @Override
    public void onCreate() {
        super.onCreate();
        initializeTheme();
    }

    private void initializeTheme() {
        SharedPreferences prefs = getSharedPreferences(
                AppConstants.PREFS_NAME, MODE_PRIVATE);
        boolean isDarkMode = prefs.getBoolean(AppConstants.KEY_DARK_MODE, false);
        AppCompatDelegate.setDefaultNightMode(
                isDarkMode ? AppCompatDelegate.MODE_NIGHT_YES : AppCompatDelegate.MODE_NIGHT_NO);
    }
}
