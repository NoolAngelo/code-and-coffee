package com.example.codeandcoffee;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.Switch;

public class MainActivityProfile extends AppCompatActivity {
    private ImageButton btn_back_to_main;
    private Switch switchDark;
    private static final String PREFS = "prefs";
    private static final String KEY_DARK = "dark_mode";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_profile);

        btn_back_to_main = findViewById(R.id.btnback_to_main);
        if (btn_back_to_main != null) {
            btn_back_to_main.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(MainActivityProfile.this, MainActivity2.class);
                    startActivity(intent);
                }
            });
        }

        switchDark = findViewById(R.id.swtich_dark);
        if (switchDark != null) {
            // Load persisted state
            SharedPreferences prefs = getSharedPreferences(PREFS, MODE_PRIVATE);
            boolean dark = prefs.getBoolean(KEY_DARK, false);
            switchDark.setChecked(dark);
            AppCompatDelegate.setDefaultNightMode(dark ? AppCompatDelegate.MODE_NIGHT_YES : AppCompatDelegate.MODE_NIGHT_NO);

            switchDark.setOnCheckedChangeListener((buttonView, isChecked) -> {
                AppCompatDelegate.setDefaultNightMode(isChecked ? AppCompatDelegate.MODE_NIGHT_YES : AppCompatDelegate.MODE_NIGHT_NO);
                prefs.edit().putBoolean(KEY_DARK, isChecked).apply();
            });
        }
    }
}