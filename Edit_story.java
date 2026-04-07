package com.example.inkverse;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.PickVisualMediaRequest;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

public class Edit_profile extends AppCompatActivity {

    ImageView backBtn, changeProfilePic;
    EditText fullNameInput, usernameInput, bioInput, emailInput;
    Button saveBtn, cancelBtn;

    // --- ACTIVITY RESULT LAUNCHER FOR PHOTO PICKER ---
    ActivityResultLauncher<PickVisualMediaRequest> pickMedia = registerForActivityResult(new ActivityResultContracts.PickVisualMedia(), uri -> {
        if (uri != null) {
            // Set the selected image to the ImageView
            changeProfilePic.setImageURI(uri);
            Toast.makeText(this, "Profile picture updated", Toast.LENGTH_SHORT).show();
        } else {
            // Handle case where no image was selected
            Toast.makeText(this, "No image selected", Toast.LENGTH_SHORT).show();
        }
    });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_profile);

        // ----------- FIND VIEWS ----------
        backBtn = findViewById(R.id.backBtn);
        changeProfilePic = findViewById(R.id.changeProfilePic);
        usernameInput = findViewById(R.id.username);
        emailInput = findViewById(R.id.email);
        saveBtn = findViewById(R.id.saveBtn);
        cancelBtn = findViewById(R.id.cancelBtn);

        // ----------- BACK BUTTON ----------
        backBtn.setOnClickListener(v -> finish());

        // ----------- SAVE BUTTON ----------
        saveBtn.setOnClickListener(v -> saveProfile());

        // ----------- CANCEL BUTTON ----------
        cancelBtn.setOnClickListener(v -> finish());

        // ----------- CHANGE PROFILE PICTURE ----------
        changeProfilePic.setOnClickListener(v ->
                // Launch the photo picker and let the user choose only images.
                pickMedia.launch(new PickVisualMediaRequest.Builder().setMediaType(ActivityResultContracts.PickVisualMedia.ImageOnly.INSTANCE).build()));
    }

    private void saveProfile() {
        String fullName = fullNameInput.getText().toString().trim();
        String username = usernameInput.getText().toString().trim();
        String email = emailInput.getText().toString().trim();

        // Simple validation
        if (fullName.isEmpty() || username.isEmpty() || email.isEmpty()) {
            Toast.makeText(this, "Please fill all required fields", Toast.LENGTH_SHORT).show();
            return;
        }

        Toast.makeText(this, "Profile Updated!", Toast.LENGTH_SHORT).show();

        // After saving, return to Profile page
        Intent intent = new Intent(Edit_profile.this, profile.class);
        startActivity(intent);
        finish();
    }
}
