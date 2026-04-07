package com.example.inkverse;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Button;

public class Bookdetails extends AppCompatActivity {

    ImageView backBtn, bookCover;
    TextView bookTitle, bookAuthor, bookDescription;
    Button readButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bookdetails); // Corrected XML file name

        // 🔹 Linking XML views
        backBtn = findViewById(R.id.backBtn);
        bookCover = findViewById(R.id.bookCover);
        bookTitle = findViewById(R.id.bookTitle);
        bookAuthor = findViewById(R.id.bookAuthor);
        readButton = findViewById(R.id.readButton);
        bookDescription = findViewById(R.id.bookDescription);

        // 🔹 Receive data from Intent
        String title = getIntent().getStringExtra("title");
        String author = getIntent().getStringExtra("author");
        int image = getIntent().getIntExtra("image", 0);
        String description = getIntent().getStringExtra("description");

        // 🔹 Set data to UI
        if (title != null) bookTitle.setText(title);
        if (author != null) bookAuthor.setText(author);
        if (description != null) bookDescription.setText(description);
        if (image != 0) bookCover.setImageResource(image);

        // 🔹 Back Button Function
        backBtn.setOnClickListener(v -> finish());

        // 🔹 Read Button (opens reading page or future feature)
        readButton.setOnClickListener(v -> {
            Intent intent = new Intent(Bookdetails.this, activity_read.class);
            startActivity(intent);
        });
    }
}
