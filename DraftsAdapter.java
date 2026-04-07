package com.example.inkverse;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class drafts extends AppCompatActivity {

    RecyclerView draftsRecycler;
    ImageView addDraftBtn;
    DraftsAdapter adapter;
    ArrayList<DraftModel> draftList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_drafts);

        draftsRecycler = findViewById(R.id.draftsRecycler);
        addDraftBtn = findViewById(R.id.addDraftBtn);

        draftsRecycler.setLayoutManager(new LinearLayoutManager(this));

        // Load drafts from database/API later
        draftList.add(new DraftModel(1, "Untitled Story 1", "This is a draft", "2024-01-01"));
        draftList.add(new DraftModel(2, "My Epic Fantasy", "This is another draft", "2024-01-02"));

        adapter = new DraftsAdapter(this, draftList);
        draftsRecycler.setAdapter(adapter);

        addDraftBtn.setOnClickListener(v ->
                startActivity(new Intent(drafts.this, New_Story.class))
        );
    }
}
