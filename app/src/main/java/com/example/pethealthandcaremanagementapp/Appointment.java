package com.example.pethealthandcaremanagementapp;

public class Appointment {
    private int id, userId, petId;
    private String petName, vetName, clinicName, date, time, reason, status;

    public Appointment(int id, int userId, int petId, String petName, String vetName,
                       String clinicName, String date, String time, String reason, String status) {
        this.id = id;
        this.userId = userId;
        this.petId = petId;
        this.petName = petName;
        this.vetName = vetName;
        this.clinicName = clinicName;
        this.date = date;
        this.time = time;
        this.reason = reason;
        this.status = status;
    }

    public int getId() { return id; }
    public int getUserId() { return userId; }
    public int getPetId() { return petId; }
    public String getPetName() { return petName; }
    public String getVetName() { return vetName; }
    public String getClinicName() { return clinicName; }
    public String getDate() { return date; }
    public String getTime() { return time; }
    public String getReason() { return reason; }
    public String getStatus() { return status; }
}