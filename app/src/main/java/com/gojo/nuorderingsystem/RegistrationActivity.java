package com.gojo.nuorderingsystem;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class RegistrationActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registration);

        EditText edtName = findViewById(R.id.edtName);
        EditText edtAddress = findViewById(R.id.edtAddress);
        EditText edtEmail = findViewById(R.id.edtEmail);
        EditText edtContact = findViewById(R.id.edtContact);
        EditText edtPassword = findViewById(R.id.edtPassword);
        EditText edtConfirmPassword = findViewById(R.id.edtConfirmPassword);
        Button btnRegister = findViewById(R.id.btnRegister);

        btnRegister.setOnClickListener(v -> {
            String name = edtName.getText().toString().trim();
            String address = edtAddress.getText().toString().trim();
            String email = edtEmail.getText().toString().trim();
            String contact = edtContact.getText().toString().trim();
            String password = edtPassword.getText().toString();
            String confirm = edtConfirmPassword.getText().toString();

            // Validation: return stops navigation
            if (name.isEmpty()) {
                edtName.setError("Enter your full name");
                return;
            }
            if (address.isEmpty()) {
                edtAddress.setError("Enter your address");
                return;
            }
            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                edtEmail.setError("Enter a valid email");
                return;
            }
            if (!contact.matches("09[0-9]{9}")) {
                edtContact.setError("Use 09 + 9 digits (e.g. 09912345678)");
                return;
            }
            if (password.length() < 6) {
                edtPassword.setError("At least 6 characters");
                return;
            }
            if (!password.equals(confirm)) {
                edtConfirmPassword.setError("Passwords do not match");
                return;
            }

            // Bundle: only four profile values, never the password
            Bundle b = new Bundle();
            b.putString("name", name);
            b.putString("address", address);
            b.putString("email", email);
            b.putString("contact", contact);

            Intent i = new Intent(RegistrationActivity.this, ProfileActivity.class);
            i.putExtras(b);
            startActivity(i);
        });
    }
}