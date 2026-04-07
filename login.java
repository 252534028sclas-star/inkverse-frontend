package com.example.inkverse;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;

public class library extends AppCompatActivity {

    TextView tabCurrent, tabSaved, tabCompleted;
    View tabIndicator;
    RecyclerView recyclerCurrent, recyclerSaved, recyclerCompleted;

    Booksadapter adapterCurrent, adapterSaved, adapterCompleted;

    List<Bookmodel> currentBooks = new ArrayList<>();
    List<Bookmodel> savedBooks = new ArrayList<>();
    List<Bookmodel> completedBooks = new ArrayList<>();

    ImageView navHome, navSearch, navLibrary, navWrite, navProfile, backBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_library);
        

        // Tabs
        tabCurrent = findViewById(R.id.tabCurrent);
        tabSaved = findViewById(R.id.tabSaved);
        tabCompleted = findViewById(R.id.tabCompleted);
        tabIndicator = findViewById(R.id.tabIndicator);

        // RecyclerViews
        recyclerCurrent = findViewById(R.id.recyclerCurrent);
        recyclerSaved = findViewById(R.id.recyclerSaved);
        recyclerCompleted = findViewById(R.id.recyclerCompleted);

        // Set layout for all recyclers
        recyclerCurrent.setLayoutManager(new GridLayoutManager(this, 2));
        recyclerSaved.setLayoutManager(new GridLayoutManager(this, 2));
        recyclerCompleted.setLayoutManager(new GridLayoutManager(this, 2));

        loadBooks();

        // Adapters
        adapterCurrent = new Booksadapter(this, currentBooks);
        adapterSaved = new Booksadapter(this, savedBooks);
        adapterCompleted = new Booksadapter(this, completedBooks);

        recyclerCurrent.setAdapter(adapterCurrent);
        recyclerSaved.setAdapter(adapterSaved);
        recyclerCompleted.setAdapter(adapterCompleted);

        selectCurrent();

        // Tab clicks
        tabCurrent.setOnClickListener(v -> selectCurrent());
        tabSaved.setOnClickListener(v -> selectSaved());
        tabCompleted.setOnClickListener(v -> selectCompleted());

        // Bottom nav
        navHome = findViewById(R.id.navHome);
        navSearch = findViewById(R.id.navSearch);
        navLibrary = findViewById(R.id.navLibrary);
        navWrite = findViewById(R.id.navWrite);
        navProfile = findViewById(R.id.navProfile);

        navLibrary.setColorFilter(Color.parseColor("#00BCD4"));

        // NAVIGATION
        navHome.setOnClickListener(v -> open(homepage.class));
        navSearch.setOnClickListener(v -> open(search.class));
        navLibrary.setOnClickListener(v -> {}); // Already here
        navWrite.setOnClickListener(v -> open(write.class));
        navProfile.setOnClickListener(v -> open(profile.class));
    }

    private void open(Class<?> cls) {
        startActivity(new Intent(this, cls));
        overridePendingTransition(0,0);
        finish();
    }

    // Load sample books into lists
    private void loadBooks() {
        currentBooks.add(new Bookmodel("The Shadow Kingdom", "Emma Stone",
                R.drawable.book1, "Fantasy story...", "Fantasy"));

        savedBooks.add(new Bookmodel("The Last Mystery", "John Carter",
                R.drawable.top1, "Mystery...", "Mystery"));

        completedBooks.add(new Bookmodel("Ocean Quest", "Michael Bay",
                R.drawable.top2, "Adventure...", "Adventure"));
    }


    private void selectCurrent() {
        recyclerCurrent.setVisibility(View.VISIBLE);
        recyclerSaved.setVisibility(View.GONE);
        recyclerCompleted.setVisibility(View.GONE);

        highlight(tabCurrent);
        moveIndicator(tabCurrent);
    }

    private void selectSaved() {
        recyclerCurrent.setVisibility(View.GONE);
        recyclerSaved.setVisibility(View.VISIBLE);
        recyclerCompleted.setVisibility(View.GONE);

        highlight(tabSaved);
        moveIndicator(tabSaved);
    }

    private void selectCompleted() {
        recyclerCurrent.setVisibility(View.GONE);
        recyclerSaved.setVisibility(View.GONE);
        recyclerCompleted.setVisibility(View.VISIBLE);

        highlight(tabCompleted);
        moveIndicator(tabCompleted);
    }


    private void highlight(TextView tab) {
        tabCurrent.setTextColor(0xFF777777);
        tabSaved.setTextColor(0xFF777777);
        tabCompleted.setTextColor(0xFF777777);

        tab.setTextColor(0xFF00ACC1);
    }

    private void moveIndicator(TextView tab) {
        tabIndicator.animate().x(tab.getX()).setDuration(200).start();
    }
}
