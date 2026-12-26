
package com.example.pethealthandcaremanagementapp;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;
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

        // Long-press Context Menu ke liye RecyclerView register kiya
        registerForContextMenu(rvPets);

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

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        getMenuInflater().inflate(R.menu.pet_item_menu, menu);
    }

    @Override
    public boolean onContextItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.action_edit_pet) {
            Toast.makeText(this, "Edit Pet selected", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.action_delete_pet) {
            Toast.makeText(this, "Delete Pet selected", Toast.LENGTH_SHORT).show();
            return true;
        }
        return super.onContextItemSelected(item);
    }

    public void showPetPopupMenu(View anchorView, int petId) {
        PopupMenu popup = new PopupMenu(this, anchorView);
        popup.getMenuInflater().inflate(R.menu.pet_item_menu, popup.getMenu());
        popup.setOnMenuItemClickListener(item -> {
            int id = item.getItemId();
            if (id == R.id.action_edit_pet) {
                Intent i = new Intent(this, AddPetActivity.class);
                i.putExtra("pet_id", petId);
                startActivity(i);
                return true;
            } else if (id == R.id.action_delete_pet) {
                Toast.makeText(this, "Delete Pet selected (ID: " + petId + ")", Toast.LENGTH_SHORT).show();
                return true;
            }
            return false;
        });
        popup.show();
    }
}