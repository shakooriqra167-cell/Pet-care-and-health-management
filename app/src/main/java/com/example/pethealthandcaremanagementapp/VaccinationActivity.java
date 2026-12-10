package com.example.pethealthandcaremanagementapp;

import android.app.DatePickerDialog;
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

public class VaccinationActivity extends AppCompatActivity {
    private RecyclerView rv;
    private TextView tvEmpty;
    private DatabaseHelper dbHelper;
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vaccination);
        if (getSupportActionBar() != null) getSupportActionBar().setTitle("Vaccination Records");

        dbHelper = new DatabaseHelper(this);
        sessionManager = new SessionManager(this);
        rv = findViewById(R.id.rvVaccinations);
        tvEmpty = findViewById(R.id.tvNoVaccines);
        rv.setLayoutManager(new LinearLayoutManager(this));

        findViewById(R.id.fabAddVaccination).setOnClickListener(v -> showVacDialog(null));
        loadData();
    }

    private void loadData() {
        List<Vaccination> list = dbHelper.getVaccinationsByUser(sessionManager.getUserId());
        if (list.isEmpty()) {
            tvEmpty.setVisibility(View.VISIBLE);
            rv.setVisibility(View.GONE);
        } else {
            tvEmpty.setVisibility(View.GONE);
            rv.setVisibility(View.VISIBLE);
            rv.setAdapter(new VaccinationAdapter(list, new VaccinationAdapter.OnVacActionListener() {
                @Override public void onEdit(Vaccination vac) { showVacDialog(vac); }
                @Override public void onDelete(Vaccination vac) {
                    new AlertDialog.Builder(VaccinationActivity.this)
                            .setTitle("Delete Record")
                            .setMessage("Delete this vaccination record?")
                            .setPositiveButton("Delete", (d, w) -> {
                                dbHelper.deleteVaccination(vac.getId());
                                loadData();
                            }).setNegativeButton("Cancel", null).show();
                }
            }));
        }
    }

    private void showVacDialog(Vaccination editVac) {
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
            if (editVac != null && pets.get(i).getId() == editVac.getPetId()) selectedIdx = i;
        }
        spPet.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, petNames));
        spPet.setSelection(selectedIdx);

        EditText etVacName = new EditText(this);
        etVacName.setHint("Vaccine Name (e.g., Rabies, DHPP)");

        EditText etDate = new EditText(this);
        etDate.setHint("Vaccination Date (Tap to pick)");
        etDate.setFocusable(false);
        etDate.setOnClickListener(v -> pickDate(etDate));

        EditText etNextDate = new EditText(this);
        etNextDate.setHint("Next Due Date (Tap to pick)");
        etNextDate.setFocusable(false);
        etNextDate.setOnClickListener(v -> pickDate(etNextDate));

        if (editVac != null) {
            etVacName.setText(editVac.getVaccineName());
            etDate.setText(editVac.getVaccinationDate());
            etNextDate.setText(editVac.getNextVaccinationDate());
        }

        layout.addView(spPet);
        layout.addView(etVacName);
        layout.addView(etDate);
        layout.addView(etNextDate);

        new AlertDialog.Builder(this)
                .setTitle(editVac == null ? "Add Vaccination" : "Edit Vaccination")
                .setView(layout)
                .setPositiveButton("Save", (d, w) -> {
                    String vName = etVacName.getText().toString().trim();
                    String d1 = etDate.getText().toString().trim();
                    String d2 = etNextDate.getText().toString().trim();
                    if (vName.isEmpty() || d1.isEmpty() || d2.isEmpty()) {
                        Toast.makeText(this, "All fields are required!", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    Pet chosen = pets.get(spPet.getSelectedItemPosition());
                    if (editVac == null) {
                        dbHelper.addVaccination(sessionManager.getUserId(), chosen.getId(), chosen.getName(), vName, d1, d2);
                    } else {
                        dbHelper.updateVaccination(editVac.getId(), chosen.getId(), chosen.getName(), vName, d1, d2);
                    }
                    Toast.makeText(this, "Vaccination saved!", Toast.LENGTH_SHORT).show();
                    loadData();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void pickDate(EditText target) {
        Calendar c = Calendar.getInstance();
        new DatePickerDialog(this, (view, y, m, d) ->
                target.setText(String.format(Locale.US, "%04d-%02d-%02d", y, m + 1, d)),
                c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH)).show();
    }
}