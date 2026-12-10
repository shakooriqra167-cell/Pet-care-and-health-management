package com.example.pethealthandcaremanagementapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class PetDetailsActivity extends AppCompatActivity {
    private int petId;
    private DatabaseHelper dbHelper;
    private TextView tvName, tvBody;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pet_details);
        if (getSupportActionBar() != null) getSupportActionBar().setTitle("Pet Profile");

        dbHelper = new DatabaseHelper(this);
        petId = getIntent().getIntExtra("PET_ID", -1);

        tvName = findViewById(R.id.tvDetailPetName);
        tvBody = findViewById(R.id.tvDetailPetBody);

        findViewById(R.id.btnEditPet).setOnClickListener(v -> {
            Intent intent = new Intent(this, AddPetActivity.class);
            intent.putExtra("EDIT_PET_ID", petId);
            startActivity(intent);
        });

        findViewById(R.id.btnDeletePet).setOnClickListener(v -> confirmDelete());
    }

    @Override
    protected void onResume() {
        super.onResume();
        Pet pet = dbHelper.getPetById(petId);
        if (pet == null) {
            finish();
            return;
        }
        tvName.setText(pet.getName());
        String details = "Type: " + pet.getType() + "\n" +
                "Breed: " + (pet.getBreed().isEmpty() ? "N/A" : pet.getBreed()) + "\n" +
                "Age: " + (pet.getAge().isEmpty() ? "N/A" : pet.getAge()) + "\n" +
                "Gender: " + pet.getGender() + "\n" +
                "Weight: " + (pet.getWeight().isEmpty() ? "N/A" : pet.getWeight()) + "\n" +
                "Owner: " + pet.getOwnerName() + "\n\n" +
                "Notes:\n" + (pet.getNotes().isEmpty() ? "No additional notes." : pet.getNotes());
        tvBody.setText(details);
    }

    private void confirmDelete() {
        new AlertDialog.Builder(this)
                .setTitle("Delete Pet")
                .setMessage("Are you sure you want to delete this pet and all its health records?")
                .setPositiveButton("Delete", (d, w) -> {
                    dbHelper.deletePet(petId);
                    Toast.makeText(this, "Pet deleted", Toast.LENGTH_SHORT).show();
                    finish();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}