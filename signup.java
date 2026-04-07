package com.example.inkverse;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class search extends AppCompatActivity {

    Spinner genreSpinner;
    RecyclerView searchRecycler;
    EditText searchInput;

    Booksadapter adapter;
    List<Bookmodel> allBooks = new ArrayList<>();
    List<Bookmodel> filteredBooks = new ArrayList<>();

    ImageView navHome, navSearch, navLibrary, navWrite, navProfile;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search);

        // FIND VIEWS
        genreSpinner = findViewById(R.id.genreSpinner);
        searchRecycler = findViewById(R.id.searchRecycler);
        searchInput = findViewById(R.id.searchInput);

        navHome = findViewById(R.id.navHome);
        navSearch = findViewById(R.id.navSearch);
        navLibrary = findViewById(R.id.navLibrary);
        navWrite = findViewById(R.id.navWrite);
        navProfile = findViewById(R.id.navProfile);

        navSearch.setColorFilter(Color.parseColor("#00BCD4"));

        // LOAD BOOKS
        loadBooks();
        filteredBooks.addAll(allBooks);

        // SETUP ADAPTER
        searchRecycler.setLayoutManager(new GridLayoutManager(this, 2));
        adapter = new Booksadapter(this, filteredBooks);
        searchRecycler.setAdapter(adapter);

        // SETUP SPINNER
        ArrayAdapter<CharSequence> spinAdapter = ArrayAdapter.createFromResource(
                this,
                R.array.search_genres,
                android.R.layout.simple_spinner_item
        );
        spinAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        genreSpinner.setAdapter(spinAdapter);

        // SPINNER LISTENER
        genreSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                filterBooks();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) { }
        });

        // SEARCH INPUT LISTENER
        searchInput.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) { }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterBooks();
            }

            @Override
            public void afterTextChanged(Editable s) { }
        });

        // BOTTOM NAVIGATION
        navHome.setOnClickListener(v -> open(homepage.class));
        navSearch.setOnClickListener(v -> {});
        navLibrary.setOnClickListener(v -> open(library.class));
        navWrite.setOnClickListener(v -> open(write.class));
        navProfile.setOnClickListener(v -> open(profile.class));
    }

    private void open(Class<?> cls) {
        startActivity(new Intent(this, cls));
        overridePendingTransition(0,0);
        finish();
    }

    private void loadBooks() {

        allBooks.add(new Bookmodel("The Shadow Kingdom", "Emma Stone",
                R.drawable.book1, "Dark fantasy...", "Fantasy"));

        allBooks.add(new Bookmodel("The Last Mystery", "John Carter",
                R.drawable.top1, "Mystery thriller...", "Mystery"));

        allBooks.add(new Bookmodel("Dark Whispers", "Victoria Black",
                R.drawable.top2, "A creepy dark story...", "Horror"));

        allBooks.add(new Bookmodel("Moonlight Romance", "Sophie Turner",
                R.drawable.rec3, "Emotional romance...", "Romance"));
    }

    private void filterBooks() {
        String selectedGenre = genreSpinner.getSelectedItem().toString();
        String searchQuery = searchInput.getText().toString().toLowerCase().trim();

        filteredBooks.clear();

        for (Bookmodel b : allBooks) {
            boolean genreMatch = selectedGenre.equals("All") || b.getGenre().equalsIgnoreCase(selectedGenre);
            boolean searchMatch = b.getTitle().toLowerCase().contains(searchQuery) || b.getAuthor().toLowerCase().contains(searchQuery);

            if (genreMatch && searchMatch) {
                filteredBooks.add(b);
            }
        }

        adapter.notifyDataSetChanged();
    }
}
