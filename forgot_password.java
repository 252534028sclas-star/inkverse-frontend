package com.example.inkverse;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Edit_story extends AppCompatActivity {

    ImageView backBtn;
    TextView storyTitleHeader;
    EditText storyContent;
    Button publishBtn;
    int draftId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_story);

        // --- FIND VIEWS ---
        backBtn = findViewById(R.id.backBtn);
        storyTitleHeader = findViewById(R.id.storyTitleHeader);
        storyContent = findViewById(R.id.storyEditor); // Corrected ID
        publishBtn = findViewById(R.id.publishBtn);

        // --- ONCLICK LISTENERS ---
        backBtn.setOnClickListener(v -> finish());

        // get draft id if passed
        if (getIntent() != null && getIntent().hasExtra("DRAFT_ID")) {
            draftId = getIntent().getIntExtra("DRAFT_ID", -1);
        }

        publishBtn.setOnClickListener(v -> {
            String storyText = storyContent.getText().toString().trim();

            if (storyText.isEmpty()) {
                Toast.makeText(Edit_story.this, "Please write something to publish.", Toast.LENGTH_SHORT).show();
                return;
            }
            
            // TODO: Implement publishing functionality
            Toast.makeText(this, "Publish feature coming soon!", Toast.LENGTH_SHORT).show();
        });
    }
}
