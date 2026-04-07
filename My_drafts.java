package com.example.inkverse;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.ImageView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    String TAG = "InkVerseMain";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // XML IDs
        ImageView logo = findViewById(R.id.logo);
        Button getStartedBtn = findViewById(R.id.getStartedBtn);;

        // ✔ Get Started → OPEN LOGIN FIRST (as you asked)
        getStartedBtn.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, login.class);
            Log.d(TAG, "Get Started clicked");
            startActivity(intent);
        });

        // Optional long-press log
        getStartedBtn.setOnLongClickListener(v -> {
            Log.d(TAG, "Long press detected");
            Toast.makeText(MainActivity.this, "Long press", Toast.LENGTH_SHORT).show();
            return true;
        });

    }
}
