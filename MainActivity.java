package com.example.inkverse;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.text.InputType;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class login extends AppCompatActivity {

    EditText username, password;
    TextView signUpRedirect, backBtn, forgot, showHide;
    Button loginBtn;
    boolean isPasswordVisible = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // IDs
        username = findViewById(R.id.username);
        password = findViewById(R.id.password);
        loginBtn = findViewById(R.id.loginBtn);
        signUpRedirect = findViewById(R.id.signUpRedirect);
        backBtn = findViewById(R.id.backBtn);
        forgot = findViewById(R.id.forgot);
        showHide = findViewById(R.id.showHide);

        // SHOW / HIDE PASSWORD
        showHide.setOnClickListener(v -> {
            if (isPasswordVisible) {
                password.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
                showHide.setText("SHOW");
                isPasswordVisible = false;
            } else {
                password.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
                showHide.setText("HIDE");
                isPasswordVisible = true;
            }
            password.setSelection(password.getText().length());
        });

        // LOGIN → Homepage
        loginBtn.setOnClickListener(v -> {

            String user = username.getText().toString().trim();
            String pass = password.getText().toString().trim();

            if (user.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Please enter all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            // Redirect to homepage
            Intent intent = new Intent(login.this, homepage.class);
            intent.putExtra("userName", user);
            startActivity(intent);
            finish();
        });

        // GO TO SIGNUP
        signUpRedirect.setOnClickListener(v ->
                startActivity(new Intent(login.this, signup.class))
        );

        // BACK BUTTON → MainActivity (welcome)
        backBtn.setOnClickListener(v -> {
            startActivity(new Intent(login.this, MainActivity.class));
            finish();
        });

        // FORGOT PASSWORD → ForgotPassword Activity
        forgot.setOnClickListener(v -> {
            Intent intent = new Intent(login.this, forgot_password.class);
            startActivity(intent);
        });
    }
}
