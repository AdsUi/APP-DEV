package com.gojo.nuorderingsystem;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ConfirmationActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_confirmation);

        TextView txtConfirmation = findViewById(R.id.txtConfirmation);
        TextView txtName = findViewById(R.id.txtName);

        String received = getIntent().getStringExtra("name");
        String name = received == null ? "Unknown" : received;

        txtConfirmation.setText("✓ Registration complete");
        txtName.setText(name);

        String summary = "Registration complete: " + name;

        // Implicit Intent: share only the status and name
        findViewById(R.id.btnShare).setOnClickListener(v -> {
            Intent share = new Intent(Intent.ACTION_SEND);
            share.setType("text/plain");
            share.putExtra(Intent.EXTRA_TEXT, summary);
            startActivity(Intent.createChooser(share, "Share summary"));
        });

        // Flags: go back to the login screen and clear the old back stack
        findViewById(R.id.btnHome).setOnClickListener(v -> {
            Intent home = new Intent(ConfirmationActivity.this, MainActivity.class);
            home.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK
                    | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(home);
            finish();
        });
    }
}