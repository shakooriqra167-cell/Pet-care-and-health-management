package com.example.pethealthandcaremanagementapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class DashboardActivity extends AppCompatActivity {
    private TextView tvWelcome, tvTotalPets, tvUpcomingVisits, tvTotalVaccines, tvTotalMedicines;
    private DatabaseHelper dbHelper;
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        int savedMode = getSharedPreferences("app_prefs", MODE_PRIVATE)
                .getInt("night_mode", AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM);
        AppCompatDelegate.setDefaultNightMode(savedMode);

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        dbHelper = new DatabaseHelper(this);
        sessionManager = new SessionManager(this);

        tvWelcome = findViewById(R.id.tvWelcomeUser);
        tvTotalPets = findViewById(R.id.tvTotalPets);
        tvUpcomingVisits = findViewById(R.id.tvUpcomingAppointments);
        tvTotalVaccines = findViewById(R.id.tvTotalVaccines);
        tvTotalMedicines = findViewById(R.id.tvTotalMedicines);

        Button btnAddPet = findViewById(R.id.btnQuickAddPet);
        Button btnMedicines = findViewById(R.id.btnQuickMedicines);
        Button btnAppointments = findViewById(R.id.btnQuickAppointments);

        btnAddPet.setOnClickListener(v -> startActivity(new Intent(this, AddPetActivity.class)));
        btnMedicines.setOnClickListener(v -> startActivity(new Intent(this, MedicineActivity.class)));
        btnAppointments.setOnClickListener(v -> startActivity(new Intent(this, AppointmentActivity.class)));

        findViewById(R.id.cardPetsCount).setOnClickListener(v -> startActivity(new Intent(this, PetActivity.class)));
        findViewById(R.id.cardVaccinesCount).setOnClickListener(v -> startActivity(new Intent(this, VaccinationActivity.class)));
        findViewById(R.id.cardMedicinesCount).setOnClickListener(v -> startActivity(new Intent(this, MedicineActivity.class)));
        findViewById(R.id.cardAppointmentsCount).setOnClickListener(v -> startActivity(new Intent(this, AppointmentActivity.class)));

        BottomNavigationView bottomNav = findViewById(R.id.bottomNavigation);
        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_home) return true;
            if (id == R.id.nav_pets) startActivity(new Intent(this, PetActivity.class));
            else if (id == R.id.nav_vaccines) startActivity(new Intent(this, VaccinationActivity.class));
            else if (id == R.id.nav_appointments) startActivity(new Intent(this, AppointmentActivity.class));
            else if (id == R.id.nav_profile) startActivity(new Intent(this, ProfileActivity.class));
            return true;
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        int userId = sessionManager.getUserId();
        tvWelcome.setText("Hello, " + sessionManager.getUserName() + "!");
        tvTotalPets.setText(String.valueOf(dbHelper.getCountForUser(DatabaseHelper.TABLE_PETS, userId)));
        tvTotalVaccines.setText(String.valueOf(dbHelper.getCountForUser(DatabaseHelper.TABLE_VACCINATIONS, userId)));
        tvTotalMedicines.setText(String.valueOf(dbHelper.getCountForUser(DatabaseHelper.TABLE_MEDICINES, userId)));
        tvUpcomingVisits.setText(String.valueOf(dbHelper.getUpcomingAppointmentsCount(userId)));
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_options_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.menu_webview) {
            startActivity(new Intent(this, CareGuideWebViewActivity.class));
            return true;
        } else if (id == R.id.menu_api_sync) {
            startActivity(new Intent(this, PetTipsApiActivity.class));
            return true;
        } else if (id == R.id.menu_dark_mode) {
            int currentMode = AppCompatDelegate.getDefaultNightMode();
            int nextMode = (currentMode == AppCompatDelegate.MODE_NIGHT_YES)
                    ? AppCompatDelegate.MODE_NIGHT_NO
                    : AppCompatDelegate.MODE_NIGHT_YES;
            getSharedPreferences("app_prefs", MODE_PRIVATE)
                    .edit()
                    .putInt("night_mode", nextMode)
                    .apply();
            AppCompatDelegate.setDefaultNightMode(nextMode);
            recreate();
            return true;
        } else if (id == R.id.menu_logout) {
            sessionManager.logoutUser();
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}