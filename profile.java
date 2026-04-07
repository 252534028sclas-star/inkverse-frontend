package com.example.inkverse;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.PickVisualMediaRequest;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

public class New_Story extends AppCompatActivity {

    ImageView backBtn, changeProfilePic;
    Spinner genreSpinner;
    Button saveStoryBtn;
    EditText storyTitle, storyDescription;

    // --- ACTIVITY RESULT LAUNCHER FOR PHOTO PICKER ---
    ActivityResultLauncher<PickVisualMediaRequest> pickMedia = registerForActivityResult(new ActivityResultContracts.PickVisualMedia(), uri -> {
        if (uri != null) {
            // Set the selected image to the ImageView
            changeProfilePic.setImageURI(uri);
        } else {
            // Handle case where no image was selected
            Toast.makeText(this, "No image selected", Toast.LENGTH_SHORT).show();
        }
    });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_new_story);

        // ---------------- FIND VIEWS ----------------
        backBtn = findViewById(R.id.backBtn);
        changeProfilePic = findViewById(R.id.changeProfilePic);
        storyTitle = findViewById(R.id.storyTitle);
        genreSpinner = findViewById(R.id.genreSpinner);
        storyDescription = findViewById(R.id.storyDescription);
        saveStoryBtn = findViewById(R.id.saveStoryBtn);

        // ---------------- BACK BUTTON ----------------
        backBtn.setOnClickListener(v -> finish());

        // ---------------- COVER UPLOAD ----------------
        changeProfilePic.setOnClickListener(v -> pickMedia.launch(new PickVisualMediaRequest.Builder()
                .setMediaType(ActivityResultContracts.PickVisualMedia.ImageOnly.INSTANCE)
                .build()));

        // ----------------- GENRE SPINNER -----------------
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                R.array.story_genres, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        genreSpinner.setAdapter(adapter);

        // ---------------- SAVE STORY ----------------
        saveStoryBtn.setOnClickListener(v -> saveStory());
    }

    private void saveStory() {
        String title = storyTitle.getText().toString().trim();
        String genre = genreSpinner.getSelectedItem().toString();
        String description = storyDescription.getText().toString().trim();

        // Basic validation
        if (title.isEmpty()) {
            Toast.makeText(this, "Please enter a story title", Toast.LENGTH_SHORT).show();
            return;
        }

        if (genre.equals("Select a genre")) {
            Toast.makeText(this, "Please select a genre", Toast.LENGTH_SHORT).show();
            return;
        }

        if (description.isEmpty()) {
            Toast.makeText(this, "Please enter a description", Toast.LENGTH_SHORT).show();
            return;
        }

        // In a real app, you would save this to a database
        Toast.makeText(this, "Story Saved!", Toast.LENGTH_SHORT).show();

        // Go back to the Write page
        Intent intent = new Intent(New_Story.this, write.class);
        startActivity(intent);

        finish();
    }
}
