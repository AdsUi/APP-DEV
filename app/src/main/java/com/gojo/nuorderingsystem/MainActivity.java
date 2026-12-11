package com.gojo.nuorderingsystem;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etUsername, etPassword;
    Button btnLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);

        // Login validation + Explicit Intent to the dashboard
        btnLogin.setOnClickListener(v -> {
            String username = etUsername.getText().toString().trim();
            String password = etPassword.getText().toString();

            if (username.equals("student") && password.equals("12345")) {
                Toast.makeText(MainActivity.this, "Login Successful!",
                        Toast.LENGTH_SHORT).show();

                // Pass the username (never the password)
                Intent intent = new Intent(MainActivity.this, DashboardActivity.class);
                intent.putExtra("username", username);
                startActivity(intent);
            } else {
                Toast.makeText(MainActivity.this, "Invalid username or password!",
                        Toast.LENGTH_SHORT).show();
            }
        });

        // Explicit Intent: open the registration screen
        findViewById(R.id.txtRegister).setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, RegistrationActivity.class)));
    }
}