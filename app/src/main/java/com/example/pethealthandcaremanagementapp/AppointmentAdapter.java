package com.example.pethealthandcaremanagementapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class AppointmentAdapter extends RecyclerView.Adapter<AppointmentAdapter.AppViewHolder> {
    public interface OnAppActionListener {
        void onEdit(Appointment app);
        void onDelete(Appointment app);
    }

    private final List<Appointment> list;
    private final OnAppActionListener listener;

    public AppointmentAdapter(List<Appointment> list, OnAppActionListener listener) {
        this.list = list;
        this.listener = listener;
    }

    @NonNull
    @Override
    public AppViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_appointment, parent, false);
        return new AppViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull AppViewHolder h, int position) {
        Appointment a = list.get(position);
        h.tvPetClinic.setText(a.getPetName() + " • " + a.getClinicName());
        h.tvVetDateTime.setText("Dr. " + a.getVetName() + " • " + a.getDate() + " at " + a.getTime());
        h.tvReasonStatus.setText("Status: " + a.getStatus() +
                (a.getReason().isEmpty() ? "" : " | Reason: " + a.getReason()));
        h.btnEdit.setOnClickListener(v -> listener.onEdit(a));
        h.btnDelete.setOnClickListener(v -> listener.onDelete(a));
    }

    @Override
    public int getItemCount() { return list.size(); }

    static class AppViewHolder extends RecyclerView.ViewHolder {
        TextView tvPetClinic, tvVetDateTime, tvReasonStatus;
        ImageButton btnEdit, btnDelete;
        public AppViewHolder(@NonNull View itemView) {
            super(itemView);
            tvPetClinic = itemView.findViewById(R.id.tvAppPetClinic);
            tvVetDateTime = itemView.findViewById(R.id.tvAppVetDateTime);
            tvReasonStatus = itemView.findViewById(R.id.tvAppReasonStatus);
            btnEdit = itemView.findViewById(R.id.btnEditApp);
            btnDelete = itemView.findViewById(R.id.btnDeleteApp);
        }
    }
}