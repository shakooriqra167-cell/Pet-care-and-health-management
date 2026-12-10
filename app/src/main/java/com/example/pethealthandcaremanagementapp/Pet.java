package com.example.pethealthandcaremanagementapp;

public class Pet {
    private int id, userId;
    private String name, type, breed, age, gender, weight, ownerName, notes;

    public Pet(int id, int userId, String name, String type, String breed,
               String age, String gender, String weight, String ownerName, String notes) {
        this.id = id;
        this.userId = userId;
        this.name = name;
        this.type = type;
        this.breed = breed;
        this.age = age;
        this.gender = gender;
        this.weight = weight;
        this.ownerName = ownerName;
        this.notes = notes;
    }

    public int getId() { return id; }
    public int getUserId() { return userId; }
    public String getName() { return name; }
    public String getType() { return type; }
    public String getBreed() { return breed; }
    public String getAge() { return age; }
    public String getGender() { return gender; }
    public String getWeight() { return weight; }
    public String getOwnerName() { return ownerName; }
    public String getNotes() { return notes; }
}