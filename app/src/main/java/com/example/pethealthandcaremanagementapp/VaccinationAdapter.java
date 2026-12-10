package com.example.pethealthandcaremanagementapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class VaccinationAdapter extends RecyclerView.Adapter<VaccinationAdapter.VacViewHolder> {
    public interface OnVacActionListener {
        void onEdit(Vaccination vac);
        void onDelete(Vaccination vac);
    }

    private final List<Vaccination> list;
    private final OnVacActionListener listener;

    public VaccinationAdapter(List<Vaccination> list, OnVacActionListener listener) {
        this.list = list;
        this.listener = listener;
    }

    @NonNull
    @Override
    public VacViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_vaccination, parent, false);
        return new VacViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VacViewHolder h, int position) {
        Vaccination v = list.get(position);
        h.tvName.setText(v.getVaccineName());
        h.tvPet.setText("Pet: " + v.getPetName());
        h.tvDates.setText("Given: " + v.getVaccinationDate() + "  |  Next Reminder: " + v.getNextVaccinationDate());
        h.btnEdit.setOnClickListener(view -> listener.onEdit(v));
        h.btnDelete.setOnClickListener(view -> listener.onDelete(v));
    }

    @Override
    public int getItemCount() { return list.size(); }

    static class VacViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvPet, tvDates;
        ImageButton btnEdit, btnDelete;
        public VacViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvVacName);
            tvPet = itemView.findViewById(R.id.tvVacPet);
            tvDates = itemView.findViewById(R.id.tvVacDates);
            btnEdit = itemView.findViewById(R.id.btnEditVac);
            btnDelete = itemView.findViewById(R.id.btnDeleteVac);
        }
    }
}