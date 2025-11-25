package com.example.codeandcoffee;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

import android.content.SharedPreferences;
import android.os.Bundle;

import com.example.codeandcoffee.databinding.ActivityProfileBinding;

/**
 * User profile screen with settings for dark mode and notifications.
 */
public class ProfileActivity extends AppCompatActivity {
    private ActivityProfileBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityProfileBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setupBackButton();
        setupDarkModeSwitch();
        setupNotificationSwitch();
        setupEditProfileButton();
    }

    private void setupBackButton() {
        binding.btnbackToMain.setOnClickListener(v -> finish());
    }

    private void setupDarkModeSwitch() {
        SharedPreferences prefs = getSharedPreferences(
                AppConstants.PREFS_NAME, MODE_PRIVATE);
        boolean isDarkMode = prefs.getBoolean(AppConstants.KEY_DARK_MODE, false);
        
        binding.switchDarkMode.setChecked(isDarkMode);
        
        binding.switchDarkMode.setOnCheckedChangeListener((buttonView, isChecked) -> {
            AppCompatDelegate.setDefaultNightMode(
                    isChecked ? AppCompatDelegate.MODE_NIGHT_YES : AppCompatDelegate.MODE_NIGHT_NO);
            prefs.edit().putBoolean(AppConstants.KEY_DARK_MODE, isChecked).apply();
        });
    }

    private void setupNotificationSwitch() {
        SharedPreferences prefs = getSharedPreferences(
                AppConstants.PREFS_NAME, MODE_PRIVATE);
        boolean notificationsEnabled = prefs.getBoolean(AppConstants.KEY_NOTIFICATIONS, true);
        
        binding.switchNotification.setChecked(notificationsEnabled);
        
        binding.switchNotification.setOnCheckedChangeListener((buttonView, isChecked) -> {
            prefs.edit().putBoolean(AppConstants.KEY_NOTIFICATIONS, isChecked).apply();
        });
    }

    private void setupEditProfileButton() {
        binding.btnEditProfile.setOnClickListener(v -> {
            // TODO: Implement edit profile functionality
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        binding = null;
    }
}
