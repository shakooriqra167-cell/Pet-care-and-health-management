package com.example.pethealthandcaremanagementapp;

public class Medicine {
    private int id, userId, petId;
    private String petName, medicineName, dosage, startDate, endDate, instructions;

    public Medicine(int id, int userId, int petId, String petName, String medicineName,
                    String dosage, String startDate, String endDate, String instructions) {
        this.id = id;
        this.userId = userId;
        this.petId = petId;
        this.petName = petName;
        this.medicineName = medicineName;
        this.dosage = dosage;
        this.startDate = startDate;
        this.endDate = endDate;
        this.instructions = instructions;
    }

    public int getId() { return id; }
    public int getUserId() { return userId; }
    public int getPetId() { return petId; }
    public String getPetName() { return petName; }
    public String getMedicineName() { return medicineName; }
    public String getDosage() { return dosage; }
    public String getStartDate() { return startDate; }
    public String getEndDate() { return endDate; }
    public String getInstructions() { return instructions; }
}