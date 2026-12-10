package com.example.pethealthandcaremanagementapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class DashboardActivity extends AppCompatActivity {
    private TextView tvWelcome, tvTotalPets, tvUpcomingVisits, tvTotalVaccines, tvTotalMedicines;
    private DatabaseHelper dbHelper;
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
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
}