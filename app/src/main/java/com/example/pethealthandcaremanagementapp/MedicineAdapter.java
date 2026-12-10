package com.example.pethealthandcaremanagementapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class MedicineAdapter extends RecyclerView.Adapter<MedicineAdapter.MedViewHolder> {
    public interface OnMedActionListener {
        void onEdit(Medicine med);
        void onDelete(Medicine med);
    }

    private final List<Medicine> list;
    private final OnMedActionListener listener;

    public MedicineAdapter(List<Medicine> list, OnMedActionListener listener) {
        this.list = list;
        this.listener = listener;
    }

    @NonNull
    @Override
    public MedViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_medicine, parent, false);
        return new MedViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull MedViewHolder h, int position) {
        Medicine m = list.get(position);
        h.tvName.setText(m.getMedicineName());
        h.tvPetDosage.setText("Pet: " + m.getPetName() + " • " + m.getDosage());
        h.tvDatesInstr.setText(m.getStartDate() + " to " + m.getEndDate() +
                (m.getInstructions().isEmpty() ? "" : " | " + m.getInstructions()));
        h.btnEdit.setOnClickListener(v -> listener.onEdit(m));
        h.btnDelete.setOnClickListener(v -> listener.onDelete(m));
    }

    @Override
    public int getItemCount() { return list.size(); }

    static class MedViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvPetDosage, tvDatesInstr;
        ImageButton btnEdit, btnDelete;
        public MedViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvMedName);
            tvPetDosage = itemView.findViewById(R.id.tvMedPetDosage);
            tvDatesInstr = itemView.findViewById(R.id.tvMedDatesInstr);
            btnEdit = itemView.findViewById(R.id.btnEditMed);
            btnDelete = itemView.findViewById(R.id.btnDeleteMed);
        }
    }
}