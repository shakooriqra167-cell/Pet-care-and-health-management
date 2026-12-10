package com.example.pethealthandcaremanagementapp;

public class Vaccination {
    private int id, userId, petId;
    private String petName, vaccineName, vaccinationDate, nextVaccinationDate;

    public Vaccination(int id, int userId, int petId, String petName,
                       String vaccineName, String vaccinationDate, String nextVaccinationDate) {
        this.id = id;
        this.userId = userId;
        this.petId = petId;
        this.petName = petName;
        this.vaccineName = vaccineName;
        this.vaccinationDate = vaccinationDate;
        this.nextVaccinationDate = nextVaccinationDate;
    }

    public int getId() { return id; }
    public int getUserId() { return userId; }
    public int getPetId() { return petId; }
    public String getPetName() { return petName; }
    public String getVaccineName() { return vaccineName; }
    public String getVaccinationDate() { return vaccinationDate; }
    public String getNextVaccinationDate() { return nextVaccinationDate; }
}