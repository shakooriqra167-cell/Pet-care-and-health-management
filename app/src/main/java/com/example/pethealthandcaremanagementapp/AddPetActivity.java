package com.example.pethealthandcaremanagementapp;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class AddPetActivity extends AppCompatActivity {
    private EditText etName, etBreed, etAge, etWeight, etOwner, etNotes;
    private Spinner spinnerType, spinnerGender;
    private DatabaseHelper dbHelper;
    private SessionManager sessionManager;
    private int editPetId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_pet);

        dbHelper = new DatabaseHelper(this);
        sessionManager = new SessionManager(this);

        etName = findViewById(R.id.etPetName);
        etBreed = findViewById(R.id.etPetBreed);
        etAge = findViewById(R.id.etPetAge);
        etWeight = findViewById(R.id.etPetWeight);
        etOwner = findViewById(R.id.etPetOwner);
        etNotes = findViewById(R.id.etPetNotes);
        spinnerType = findViewById(R.id.spinnerPetType);
        spinnerGender = findViewById(R.id.spinnerPetGender);
        Button btnSave = findViewById(R.id.btnSavePet);

        String[] types = {"Dog", "Cat", "Bird", "Other"};
        String[] genders = {"Male", "Female"};
        spinnerType.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, types));
        spinnerGender.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, genders));

        etOwner.setText(sessionManager.getUserName());

        editPetId = getIntent().getIntExtra("EDIT_PET_ID", -1);
        if (editPetId != -1) {
            if (getSupportActionBar() != null) getSupportActionBar().setTitle("Edit Pet");
            btnSave.setText("Update Pet");
            Pet pet = dbHelper.getPetById(editPetId);
            if (pet != null) {
                etName.setText(pet.getName());
                etBreed.setText(pet.getBreed());
                etAge.setText(pet.getAge());
                etWeight.setText(pet.getWeight());
                etOwner.setText(pet.getOwnerName());
                etNotes.setText(pet.getNotes());
                for (int i = 0; i < types.length; i++) {
                    if (types[i].equals(pet.getType())) spinnerType.setSelection(i);
                }
                for (int i = 0; i < genders.length; i++) {
                    if (genders[i].equals(pet.getGender())) spinnerGender.setSelection(i);
                }
            }
        } else {
            if (getSupportActionBar() != null) getSupportActionBar().setTitle("Add New Pet");
        }

        btnSave.setOnClickListener(v -> savePet());
    }

    private void savePet() {
        String name = etName.getText().toString().trim();
        String owner = etOwner.getText().toString().trim();
        if (name.isEmpty()) {
            etName.setError("Pet name is required");
            return;
        }
        if (owner.isEmpty()) {
            etOwner.setError("Owner name is required");
            return;
        }

        String type = spinnerType.getSelectedItem().toString();
        String gender = spinnerGender.getSelectedItem().toString();
        String breed = etBreed.getText().toString().trim();
        String age = etAge.getText().toString().trim();
        String weight = etWeight.getText().toString().trim();
        String notes = etNotes.getText().toString().trim();

        if (editPetId == -1) {
            dbHelper.addPet(sessionManager.getUserId(), name, type, breed, age, gender, weight, owner, notes);
            Toast.makeText(this, "Pet saved successfully!", Toast.LENGTH_SHORT).show();
        } else {
            dbHelper.updatePet(editPetId, name, type, breed, age, gender, weight, owner, notes);
            Toast.makeText(this, "Pet updated successfully!", Toast.LENGTH_SHORT).show();
        }
        finish();
    }
}