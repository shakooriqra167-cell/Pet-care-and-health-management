package com.example.pethealthandcaremanagementapp;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {
    private EditText etName, etEmail, etNewPass;
    private DatabaseHelper dbHelper;
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);
        if (getSupportActionBar() != null) getSupportActionBar().setTitle("Profile & Settings");

        dbHelper = new DatabaseHelper(this);
        sessionManager = new SessionManager(this);

        etName = findViewById(R.id.etProfileName);
        etEmail = findViewById(R.id.etProfileEmail);
        etNewPass = findViewById(R.id.etProfileNewPassword);

        etName.setText(sessionManager.getUserName());
        etEmail.setText(sessionManager.getUserEmail());

        findViewById(R.id.btnUpdateProfile).setOnClickListener(v -> updateProfile());
        findViewById(R.id.btnLogout).setOnClickListener(v -> confirmLogout());
    }

    private void updateProfile() {
        String name = etName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String pass = etNewPass.getText().toString().trim();

        if (name.isEmpty() || email.isEmpty() || !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            Toast.makeText(this, "Enter valid name and email", Toast.LENGTH_SHORT).show();
            return;
        }
        if (!pass.isEmpty() && pass.length() < 6) {
            etNewPass.setError("Minimum 6 characters");
            return;
        }

        boolean ok = dbHelper.updateUserProfile(sessionManager.getUserId(), name, email, pass);
        if (ok) {
            sessionManager.updateUserDetails(name, email);
            etNewPass.setText("");
            Toast.makeText(this, "Profile updated successfully!", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Could not update (email may already exist)", Toast.LENGTH_SHORT).show();
        }
    }

    private void confirmLogout() {
        new AlertDialog.Builder(this)
                .setTitle("Logout")
                .setMessage("Are you sure you want to logout?")
                .setPositiveButton("Logout", (d, w) -> {
                    sessionManager.logoutUser();
                    Intent intent = new Intent(this, LoginActivity.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(intent);
                    finish();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}