package com.gojo.nuorderingsystem;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        TextView txtWelcome = findViewById(R.id.txtWelcome);
        RadioGroup rgDrink = findViewById(R.id.rgDrink);
        Button btnShare = findViewById(R.id.btnShare);

        // Receive the username sent by MainActivity
        String username = getIntent().getStringExtra("username");
        if (username == null || username.isEmpty()) {
            username = "Guest";
        }
        txtWelcome.setText("Welcome, " + username + "!");

        final String customer = username;

        // Implicit Intent: share the selected drink
        btnShare.setOnClickListener(v -> {
            String drink;
            int checkedId = rgDrink.getCheckedRadioButtonId();

            if (checkedId == R.id.rbBeer) {
                drink = "Beer (₱80)";
            } else if (checkedId == R.id.rbWine) {
                drink = "Red Wine (₱250)";
            } else if (checkedId == R.id.rbWhiskey) {
                drink = "Whiskey (₱180)";
            } else if (checkedId == R.id.rbCocktail) {
                drink = "Cocktail (₱150)";
            } else {
                Toast.makeText(DashboardActivity.this,
                        "Please select a drink first!", Toast.LENGTH_SHORT).show();
                return;
            }

            Intent share = new Intent(Intent.ACTION_SEND);
            share.setType("text/plain");
            share.putExtra(Intent.EXTRA_TEXT,
                    "NU Ordering System\nCustomer: " + customer + "\nOrder: " + drink);
            startActivity(Intent.createChooser(share, "Share Order"));
        });
    }
}