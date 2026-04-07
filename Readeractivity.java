package com.example.inkverse;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

public class profile extends AppCompatActivity {

    // Bottom Nav Icons
    ImageView navHome, navSearch, navLibrary, navWrite, navProfile;

    // Profile buttons
    Button editProfileBtn, logoutBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile); // your XML file

        // ---------------------------- FIND VIEWS ----------------------------
        editProfileBtn = findViewById(R.id.editProfileBtn);
        logoutBtn = findViewById(R.id.logoutBtn);

        navHome = findViewById(R.id.navHome);
        navSearch = findViewById(R.id.navSearch);
        navLibrary = findViewById(R.id.navLibrary);
        navWrite = findViewById(R.id.navWrite);
        navProfile = findViewById(R.id.navProfile);

        // Highlight the current tab
        navProfile.setColorFilter(Color.parseColor("#00BCD4"));

        // ---------------------------- EDIT PROFILE ----------------------------
        editProfileBtn.setOnClickListener(v -> {
            Intent intent = new Intent(profile.this, Edit_profile.class);
            startActivity(intent);
        });

        // ---------------------------- LOGOUT ----------------------------
        logoutBtn.setOnClickListener(v -> {
            // You can add logout logic later
            startActivity(new Intent(profile.this, login.class));
            finish();
        });

        // ---------------------------- BOTTOM NAV ----------------------------

        navHome.setOnClickListener(v -> {
            startActivity(new Intent(profile.this, homepage.class));
            overridePendingTransition(0,0);
            finish();
        });

        navSearch.setOnClickListener(v -> {
            startActivity(new Intent(profile.this, search.class));
            overridePendingTransition(0,0);
            finish();
        });

        navLibrary.setOnClickListener(v -> {
            startActivity(new Intent(profile.this, library.class));
            overridePendingTransition(0,0);
            finish();
        });

        navWrite.setOnClickListener(v -> {
            startActivity(new Intent(profile.this, write.class));
            overridePendingTransition(0,0);
            finish();
        });

        // navProfile → STAY HERE (no action)
        navProfile.setOnClickListener(v -> {});
    }
}
