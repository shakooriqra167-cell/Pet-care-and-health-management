package com.example.pethealthandcaremanagementapp;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

public class AppointmentActivity extends AppCompatActivity {
    private RecyclerView rv;
    private TextView tvEmpty;
    private DatabaseHelper dbHelper;
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_appointment);
        if (getSupportActionBar() != null) getSupportActionBar().setTitle("Vet Appointments");

        dbHelper = new DatabaseHelper(this);
        sessionManager = new SessionManager(this);
        rv = findViewById(R.id.rvAppointments);
        tvEmpty = findViewById(R.id.tvNoAppointments);
        rv.setLayoutManager(new LinearLayoutManager(this));

        findViewById(R.id.fabAddAppointment).setOnClickListener(v -> showAppDialog(null));
        loadData();
    }

    private void loadData() {
        List<Appointment> list = dbHelper.getAppointmentsByUser(sessionManager.getUserId());
        if (list.isEmpty()) {
            tvEmpty.setVisibility(View.VISIBLE);
            rv.setVisibility(View.GONE);
        } else {
            tvEmpty.setVisibility(View.GONE);
            rv.setVisibility(View.VISIBLE);
            rv.setAdapter(new AppointmentAdapter(list, new AppointmentAdapter.OnAppActionListener() {
                @Override public void onEdit(Appointment app) { showAppDialog(app); }
                @Override public void onDelete(Appointment app) {
                    new AlertDialog.Builder(AppointmentActivity.this)
                            .setTitle("Delete Appointment")
                            .setMessage("Cancel and delete this appointment?")
                            .setPositiveButton("Delete", (d, w) -> {
                                dbHelper.deleteAppointment(app.getId());
                                loadData();
                            }).setNegativeButton("Cancel", null).show();
                }
            }));
        }
    }

    private void showAppDialog(Appointment editApp) {
        List<Pet> pets = dbHelper.getPetsByUser(sessionManager.getUserId(), "");
        if (pets.isEmpty()) {
            Toast.makeText(this, "Please add a pet first!", Toast.LENGTH_LONG).show();
            return;
        }

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(48, 24, 48, 12);

        Spinner spPet = new Spinner(this);
        List<String> petNames = new ArrayList<>();
        int selectedIdx = 0;
        for (int i = 0; i < pets.size(); i++) {
            petNames.add(pets.get(i).getName());
            if (editApp != null && pets.get(i).getId() == editApp.getPetId()) selectedIdx = i;
        }
        spPet.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, petNames));
        spPet.setSelection(selectedIdx);

        EditText etVet = new EditText(this);
        etVet.setHint("Veterinarian Name");
        EditText etClinic = new EditText(this);
        etClinic.setHint("Clinic Name");

        EditText etDate = new EditText(this);
        etDate.setHint("Appointment Date (Tap to pick)");
        etDate.setFocusable(false);
        etDate.setOnClickListener(v -> {
            Calendar c = Calendar.getInstance();
            new DatePickerDialog(this, (view, y, m, d) ->
                    etDate.setText(String.format(Locale.US, "%04d-%02d-%02d", y, m + 1, d)),
                    c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH)).show();
        });

        EditText etTime = new EditText(this);
        etTime.setHint("Appointment Time (Tap to pick)");
        etTime.setFocusable(false);
        etTime.setOnClickListener(v -> {
            Calendar c = Calendar.getInstance();
            new TimePickerDialog(this, (view, h, min) ->
                    etTime.setText(String.format(Locale.US, "%02d:%02d", h, min)),
                    c.get(Calendar.HOUR_OF_DAY), c.get(Calendar.MINUTE), true).show();
        });

        EditText etReason = new EditText(this);
        etReason.setHint("Reason for Visit");

        Spinner spStatus = new Spinner(this);
        String[] statuses = {"Upcoming", "Completed", "Cancelled"};
        spStatus.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, statuses));

        if (editApp != null) {
            etVet.setText(editApp.getVetName());
            etClinic.setText(editApp.getClinicName());
            etDate.setText(editApp.getDate());
            etTime.setText(editApp.getTime());
            etReason.setText(editApp.getReason());
            for (int i = 0; i < statuses.length; i++) {
                if (statuses[i].equals(editApp.getStatus())) spStatus.setSelection(i);
            }
        }

        layout.addView(spPet);
        layout.addView(etVet);
        layout.addView(etClinic);
        layout.addView(etDate);
        layout.addView(etTime);
        layout.addView(etReason);
        layout.addView(spStatus);

        new AlertDialog.Builder(this)
                .setTitle(editApp == null ? "Book Appointment" : "Edit Appointment")
                .setView(layout)
                .setPositiveButton("Save", (d, w) -> {
                    String vet = etVet.getText().toString().trim();
                    String clinic = etClinic.getText().toString().trim();
                    String date = etDate.getText().toString().trim();
                    String time = etTime.getText().toString().trim();
                    String reason = etReason.getText().toString().trim();
                    String status = spStatus.getSelectedItem().toString();
                    if (vet.isEmpty() || clinic.isEmpty() || date.isEmpty() || time.isEmpty()) {
                        Toast.makeText(this, "Fill all required fields!", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    Pet chosen = pets.get(spPet.getSelectedItemPosition());
                    if (editApp == null) {
                        dbHelper.addAppointment(sessionManager.getUserId(), chosen.getId(), chosen.getName(), vet, clinic, date, time, reason, status);
                    } else {
                        dbHelper.updateAppointment(editApp.getId(), chosen.getId(), chosen.getName(), vet, clinic, date, time, reason, status);
                    }
                    Toast.makeText(this, "Appointment saved!", Toast.LENGTH_SHORT).show();
                    loadData();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}