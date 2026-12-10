package com.example.pethealthandcaremanagementapp;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class PetAdapter extends RecyclerView.Adapter<PetAdapter.PetViewHolder> {
    private final Context context;
    private final List<Pet> petList;

    public PetAdapter(Context context, List<Pet> petList) {
        this.context = context;
        this.petList = petList;
    }

    @NonNull
    @Override
    public PetViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_pet, parent, false);
        return new PetViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PetViewHolder holder, int position) {
        Pet pet = petList.get(position);
        holder.tvName.setText(pet.getName());
        holder.tvInfo.setText(pet.getType() + " • " +
                (pet.getBreed().isEmpty() ? "Mixed" : pet.getBreed()) + " • " +
                (pet.getAge().isEmpty() ? "N/A" : pet.getAge()));

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, PetDetailsActivity.class);
            intent.putExtra("PET_ID", pet.getId());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() { return petList.size(); }

    static class PetViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvInfo;
        public PetViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvItemPetName);
            tvInfo = itemView.findViewById(R.id.tvItemPetInfo);
        }
    }
}