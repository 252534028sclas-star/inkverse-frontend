package com.example.inkverse;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import java.util.ArrayList;

public class homepage extends AppCompatActivity {

    ImageView bookTop1, bookTop2, bookTop3, bookContinue, bookContinue2;
    ImageView bookRec1, bookRec2, bookRec3;

    ImageView navHome, navSearch, navLibrary, navWrite, navProfile;

    ArrayList<Book> topPicks = new ArrayList<>();
    ArrayList<Book> continueReading = new ArrayList<>();
    ArrayList<Book> recommended = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_homepage);

        initViews();
        loadDynamicData();
        applyDynamicData();
        setClickListeners();
        setupBottomNav();
    }

    private void initViews() {
        bookTop1 = findViewById(R.id.bookTop1);
        bookTop2 = findViewById(R.id.bookTop2);
        bookTop3 = findViewById(R.id.bookTop3);

        bookContinue = findViewById(R.id.bookContinue);
        bookContinue2 = findViewById(R.id.bookContinue2);

        bookRec1 = findViewById(R.id.bookRec1);
        bookRec2 = findViewById(R.id.bookRec2);
        bookRec3 = findViewById(R.id.bookRec3);

        navHome = findViewById(R.id.navHome);
        navSearch = findViewById(R.id.navSearch);
        navLibrary = findViewById(R.id.navLibrary);
        navWrite = findViewById(R.id.navWrite);
        navProfile = findViewById(R.id.navProfile);
    }

    private void loadDynamicData() {

        // TOP PICKS (change values anytime)
        topPicks.add(new Book("The Last Mystery", "John Carter", R.drawable.top1));
        topPicks.add(new Book("Dark Whispers", "Victoria Black", R.drawable.top2));
        topPicks.add(new Book("The Shadow Kingdom", "Emma Stone", R.drawable.top3));

        // CONTINUE READING SECTION
        continueReading.add(new Book("The Shadow Kingdom", "Emma Stone", R.drawable.book1));
        continueReading.add(new Book("Moonlight Romance", "Sophie Turner", R.drawable.book2));

        // RECOMMENDED FOR YOU
        recommended.add(new Book("The Last Mystery", "John Carter", R.drawable.rec1));
        recommended.add(new Book("Dark Whispers", "Victoria Black", R.drawable.rec2));
        recommended.add(new Book("Moonlight Romance", "Sophie Turner", R.drawable.rec3));
    }

    private void applyDynamicData() {
        // TOP PICKS
        bookTop1.setImageResource(topPicks.get(0).image);
        bookTop2.setImageResource(topPicks.get(1).image);
        bookTop3.setImageResource(topPicks.get(2).image);

        // CONTINUE READING
        bookContinue.setImageResource(continueReading.get(0).image);
        bookContinue2.setImageResource(continueReading.get(1).image);

        // RECOMMENDED
        bookRec1.setImageResource(recommended.get(0).image);
        bookRec2.setImageResource(recommended.get(1).image);
        bookRec3.setImageResource(recommended.get(2).image);
    }

    private void setClickListeners() {

        View.OnClickListener openDetails = view -> {
            Intent intent = new Intent(homepage.this, Bookdetails.class);

            if (view.getId() == R.id.bookTop1)
                passBook(intent, topPicks.get(0));
            else if (view.getId() == R.id.bookTop2)
                passBook(intent, topPicks.get(1));
            else if (view.getId() == R.id.bookTop3)
                passBook(intent, topPicks.get(2));

            else if (view.getId() == R.id.bookContinue)
                passBook(intent, continueReading.get(0));
            else if (view.getId() == R.id.bookContinue2)
                passBook(intent, continueReading.get(1));

            else if (view.getId() == R.id.bookRec1)
                passBook(intent, recommended.get(0));
            else if (view.getId() == R.id.bookRec2)
                passBook(intent, recommended.get(1));
            else if (view.getId() == R.id.bookRec3)
                passBook(intent, recommended.get(2));

            startActivity(intent);
        };

        bookTop1.setOnClickListener(openDetails);
        bookTop2.setOnClickListener(openDetails);
        bookTop3.setOnClickListener(openDetails);
        bookContinue.setOnClickListener(openDetails);
        bookContinue2.setOnClickListener(openDetails);
        bookRec1.setOnClickListener(openDetails);
        bookRec2.setOnClickListener(openDetails);
        bookRec3.setOnClickListener(openDetails);
    }

    private void passBook(Intent intent, Book book) {
        intent.putExtra("title", book.title);
        intent.putExtra("author", book.author);
        intent.putExtra("image", book.image);
    }

    private void setupBottomNav() {
        navHome.setOnClickListener(v -> {});
        navSearch.setOnClickListener(v -> open(search.class));
        navLibrary.setOnClickListener(v -> open(library.class));
        navWrite.setOnClickListener(v -> open(write.class));
        navProfile.setOnClickListener(v -> open(profile.class));
    }

    private void open(Class<?> cls) {
        startActivity(new Intent(this, cls));
        overridePendingTransition(0,0);
        finish();
    }
}
