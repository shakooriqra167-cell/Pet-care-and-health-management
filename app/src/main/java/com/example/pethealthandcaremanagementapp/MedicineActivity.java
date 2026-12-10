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

public class MedicineActivity extends AppCompatActivity {
    private RecyclerView rv;
    private TextView tvEmpty;
    private DatabaseHelper dbHelper;
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_medicine);
        if (getSupportActionBar() != null) getSupportActionBar().setTitle("Pet Medicines");

        dbHelper = new DatabaseHelper(this);
        sessionManager = new SessionManager(this);
        rv = findViewById(R.id.rvMedicines);
        tvEmpty = findViewById(R.id.tvNoMedicines);
        rv.setLayoutManager(new LinearLayoutManager(this));

        findViewById(R.id.fabAddMedicine).setOnClickListener(v -> showMedDialog(null));
        loadData();
    }

    private void loadData() {
        List<Medicine> list = dbHelper.getMedicinesByUser(sessionManager.getUserId());
        if (list.isEmpty()) {
            tvEmpty.setVisibility(View.VISIBLE);
            rv.setVisibility(View.GONE);
        } else {
            tvEmpty.setVisibility(View.GONE);
            rv.setVisibility(View.VISIBLE);
            rv.setAdapter(new MedicineAdapter(list, new MedicineAdapter.OnMedActionListener() {
                @Override public void onEdit(Medicine med) { showMedDialog(med); }
                @Override public void onDelete(Medicine med) {
                    new AlertDialog.Builder(MedicineActivity.this)
                            .setTitle("Delete Medicine")
                            .setMessage("Delete this medicine record?")
                            .setPositiveButton("Delete", (d, w) -> {
                                dbHelper.deleteMedicine(med.getId());
                                loadData();
                            }).setNegativeButton("Cancel", null).show();
                }
            }));
        }
    }

    private void showMedDialog(Medicine editMed) {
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
            if (editMed != null && pets.get(i).getId() == editMed.getPetId()) selectedIdx = i;
        }
        spPet.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, petNames));
        spPet.setSelection(selectedIdx);

        EditText etName = new EditText(this);
        etName.setHint("Medicine Name");
        EditText etDosage = new EditText(this);
        etDosage.setHint("Dosage (e.g., 5ml twice daily)");
        EditText etStart = new EditText(this);
        etStart.setHint("Start Date (Tap to pick)");
        etStart.setFocusable(false);
        etStart.setOnClickListener(v -> pickDate(etStart));
        EditText etEnd = new EditText(this);
        etEnd.setHint("End Date (Tap to pick)");
        etEnd.setFocusable(false);
        etEnd.setOnClickListener(v -> pickDate(etEnd));
        EditText etInstr = new EditText(this);
        etInstr.setHint("Instructions (e.g., After meal)");

        if (editMed != null) {
            etName.setText(editMed.getMedicineName());
            etDosage.setText(editMed.getDosage());
            etStart.setText(editMed.getStartDate());
            etEnd.setText(editMed.getEndDate());
            etInstr.setText(editMed.getInstructions());
        }

        layout.addView(spPet);
        layout.addView(etName);
        layout.addView(etDosage);
        layout.addView(etStart);
        layout.addView(etEnd);
        layout.addView(etInstr);

        new AlertDialog.Builder(this)
                .setTitle(editMed == null ? "Add Medicine" : "Edit Medicine")
                .setView(layout)
                .setPositiveButton("Save", (d, w) -> {
                    String mName = etName.getText().toString().trim();
                    String dose = etDosage.getText().toString().trim();
                    String sDate = etStart.getText().toString().trim();
                    String eDate = etEnd.getText().toString().trim();
                    String instr = etInstr.getText().toString().trim();
                    if (mName.isEmpty() || dose.isEmpty() || sDate.isEmpty() || eDate.isEmpty()) {
                        Toast.makeText(this, "Fill all required fields!", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    Pet chosen = pets.get(spPet.getSelectedItemPosition());
                    if (editMed == null) {
                        dbHelper.addMedicine(sessionManager.getUserId(), chosen.getId(), chosen.getName(), mName, dose, sDate, eDate, instr);
                    } else {
                        dbHelper.updateMedicine(editMed.getId(), chosen.getId(), chosen.getName(), mName, dose, sDate, eDate, instr);
                    }
                    Toast.makeText(this, "Medicine saved!", Toast.LENGTH_SHORT).show();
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