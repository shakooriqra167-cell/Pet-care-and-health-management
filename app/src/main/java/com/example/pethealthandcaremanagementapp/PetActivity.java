
package com.example.pethealthandcaremanagementapp;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class PetActivity extends AppCompatActivity {
    private RecyclerView rvPets;
    private TextView tvNoPets;
    private EditText etSearch;
    private DatabaseHelper dbHelper;
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pet);
        if (getSupportActionBar() != null) getSupportActionBar().setTitle("My Pets");

        dbHelper = new DatabaseHelper(this);
        sessionManager = new SessionManager(this);

        rvPets = findViewById(R.id.rvPets);
        tvNoPets = findViewById(R.id.tvNoPets);
        etSearch = findViewById(R.id.etSearchPet);
        rvPets.setLayoutManager(new LinearLayoutManager(this));

        findViewById(R.id.fabAddPet).setOnClickListener(v ->
                startActivity(new Intent(this, AddPetActivity.class)));

        etSearch.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {
                loadPets(s.toString());
            }
            @Override public void afterTextChanged(Editable s) {}
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadPets(etSearch.getText().toString());
    }

    private void loadPets(String query) {
        List<Pet> list = dbHelper.getPetsByUser(sessionManager.getUserId(), query);
        if (list.isEmpty()) {
            tvNoPets.setVisibility(View.VISIBLE);
            rvPets.setVisibility(View.GONE);
        } else {
            tvNoPets.setVisibility(View.GONE);
            rvPets.setVisibility(View.VISIBLE);
            rvPets.setAdapter(new PetAdapter(this, list));
        }
    }
}