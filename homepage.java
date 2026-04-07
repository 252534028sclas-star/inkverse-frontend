package com.example.inkverse;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.text.InputType;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class forgot_password extends AppCompatActivity {

    EditText email, newPassword;
    TextView showHide, backBtn;
    Button resetBtn;
    boolean isVisible = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_password);

        // IDs
        email = findViewById(R.id.email);
        newPassword = findViewById(R.id.newPassword);
        showHide = findViewById(R.id.showHide);
        backBtn = findViewById(R.id.backBtn);
        resetBtn = findViewById(R.id.resetBtn);

        // SHOW / HIDE PASSWORD
        showHide.setOnClickListener(v -> {
            if (isVisible) {
                newPassword.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
                showHide.setText("SHOW");
                isVisible = false;
            } else {
                newPassword.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
                showHide.setText("HIDE");
                isVisible = true;
            }
            newPassword.setSelection(newPassword.getText().length());
        });

        // RESET BUTTON → back to login
        resetBtn.setOnClickListener(v -> {
            Toast.makeText(this, "Password Reset Successful!", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(forgot_password.this, login.class));
            finish();
        });

        // BACK BUTTON → login page
        backBtn.setOnClickListener(v -> {
            startActivity(new Intent(forgot_password.this, login.class));
            finish();
        });
    }
}
