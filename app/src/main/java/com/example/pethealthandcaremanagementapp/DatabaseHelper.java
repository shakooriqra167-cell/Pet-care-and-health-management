package com.example.pethealthandcaremanagementapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "PetHealthCare.db";
    private static final int DATABASE_VERSION = 1;

    public static final String TABLE_USERS = "Users";
    public static final String TABLE_PETS = "Pets";
    public static final String TABLE_VACCINATIONS = "Vaccinations";
    public static final String TABLE_MEDICINES = "Medicines";
    public static final String TABLE_APPOINTMENTS = "Appointments";

    public static final String COL_USER_ID = "user_id";
    public static final String COL_USER_NAME = "full_name";
    public static final String COL_USER_EMAIL = "email";
    public static final String COL_USER_PASSWORD = "password";

    public static final String COL_PET_ID = "pet_id";
    public static final String COL_PET_USER_ID = "user_id";
    public static final String COL_PET_NAME = "pet_name";
    public static final String COL_PET_TYPE = "pet_type";
    public static final String COL_PET_BREED = "breed";
    public static final String COL_PET_AGE = "age";
    public static final String COL_PET_GENDER = "gender";
    public static final String COL_PET_WEIGHT = "weight";
    public static final String COL_PET_OWNER = "owner_name";
    public static final String COL_PET_NOTES = "notes";

    public static final String COL_VAC_ID = "vac_id";
    public static final String COL_VAC_USER_ID = "user_id";
    public static final String COL_VAC_PET_ID = "pet_id";
    public static final String COL_VAC_PET_NAME = "pet_name";
    public static final String COL_VAC_NAME = "vaccine_name";
    public static final String COL_VAC_DATE = "vaccination_date";
    public static final String COL_VAC_NEXT_DATE = "next_vaccination_date";

    public static final String COL_MED_ID = "med_id";
    public static final String COL_MED_USER_ID = "user_id";
    public static final String COL_MED_PET_ID = "pet_id";
    public static final String COL_MED_PET_NAME = "pet_name";
    public static final String COL_MED_NAME = "medicine_name";
    public static final String COL_MED_DOSAGE = "dosage";
    public static final String COL_MED_START = "start_date";
    public static final String COL_MED_END = "end_date";
    public static final String COL_MED_INSTRUCTIONS = "instructions";

    public static final String COL_APP_ID = "app_id";
    public static final String COL_APP_USER_ID = "user_id";
    public static final String COL_APP_PET_ID = "pet_id";
    public static final String COL_APP_PET_NAME = "pet_name";
    public static final String COL_APP_VET = "vet_name";
    public static final String COL_APP_CLINIC = "clinic_name";
    public static final String COL_APP_DATE = "app_date";
    public static final String COL_APP_TIME = "app_time";
    public static final String COL_APP_REASON = "reason";
    public static final String COL_APP_STATUS = "status";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onConfigure(SQLiteDatabase db) {
        super.onConfigure(db);
        db.setForeignKeyConstraintsEnabled(true);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABLE_USERS + " (" +
                COL_USER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_USER_NAME + " TEXT NOT NULL, " +
                COL_USER_EMAIL + " TEXT UNIQUE NOT NULL, " +
                COL_USER_PASSWORD + " TEXT NOT NULL)");

        db.execSQL("CREATE TABLE " + TABLE_PETS + " (" +
                COL_PET_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_PET_USER_ID + " INTEGER NOT NULL, " +
                COL_PET_NAME + " TEXT NOT NULL, " +
                COL_PET_TYPE + " TEXT NOT NULL, " +
                COL_PET_BREED + " TEXT, " +
                COL_PET_AGE + " TEXT, " +
                COL_PET_GENDER + " TEXT, " +
                COL_PET_WEIGHT + " TEXT, " +
                COL_PET_OWNER + " TEXT, " +
                COL_PET_NOTES + " TEXT, " +
                "FOREIGN KEY(" + COL_PET_USER_ID + ") REFERENCES " + TABLE_USERS + "(" + COL_USER_ID + ") ON DELETE CASCADE)");

        db.execSQL("CREATE TABLE " + TABLE_VACCINATIONS + " (" +
                COL_VAC_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_VAC_USER_ID + " INTEGER NOT NULL, " +
                COL_VAC_PET_ID + " INTEGER NOT NULL, " +
                COL_VAC_PET_NAME + " TEXT NOT NULL, " +
                COL_VAC_NAME + " TEXT NOT NULL, " +
                COL_VAC_DATE + " TEXT NOT NULL, " +
                COL_VAC_NEXT_DATE + " TEXT NOT NULL, " +
                "FOREIGN KEY(" + COL_VAC_USER_ID + ") REFERENCES " + TABLE_USERS + "(" + COL_USER_ID + ") ON DELETE CASCADE, " +
                "FOREIGN KEY(" + COL_VAC_PET_ID + ") REFERENCES " + TABLE_PETS + "(" + COL_PET_ID + ") ON DELETE CASCADE)");

        db.execSQL("CREATE TABLE " + TABLE_MEDICINES + " (" +
                COL_MED_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_MED_USER_ID + " INTEGER NOT NULL, " +
                COL_MED_PET_ID + " INTEGER NOT NULL, " +
                COL_MED_PET_NAME + " TEXT NOT NULL, " +
                COL_MED_NAME + " TEXT NOT NULL, " +
                COL_MED_DOSAGE + " TEXT NOT NULL, " +
                COL_MED_START + " TEXT NOT NULL, " +
                COL_MED_END + " TEXT NOT NULL, " +
                COL_MED_INSTRUCTIONS + " TEXT, " +
                "FOREIGN KEY(" + COL_MED_USER_ID + ") REFERENCES " + TABLE_USERS + "(" + COL_USER_ID + ") ON DELETE CASCADE, " +
                "FOREIGN KEY(" + COL_MED_PET_ID + ") REFERENCES " + TABLE_PETS + "(" + COL_PET_ID + ") ON DELETE CASCADE)");

        db.execSQL("CREATE TABLE " + TABLE_APPOINTMENTS + " (" +
                COL_APP_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_APP_USER_ID + " INTEGER NOT NULL, " +
                COL_APP_PET_ID + " INTEGER NOT NULL, " +
                COL_APP_PET_NAME + " TEXT NOT NULL, " +
                COL_APP_VET + " TEXT NOT NULL, " +
                COL_APP_CLINIC + " TEXT NOT NULL, " +
                COL_APP_DATE + " TEXT NOT NULL, " +
                COL_APP_TIME + " TEXT NOT NULL, " +
                COL_APP_REASON + " TEXT, " +
                COL_APP_STATUS + " TEXT NOT NULL, " +
                "FOREIGN KEY(" + COL_APP_USER_ID + ") REFERENCES " + TABLE_USERS + "(" + COL_USER_ID + ") ON DELETE CASCADE, " +
                "FOREIGN KEY(" + COL_APP_PET_ID + ") REFERENCES " + TABLE_PETS + "(" + COL_PET_ID + ") ON DELETE CASCADE)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_APPOINTMENTS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_MEDICINES);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_VACCINATIONS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PETS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        onCreate(db);
    }

    // USERS
    public boolean checkEmailExists(String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USERS, new String[]{COL_USER_ID},
                COL_USER_EMAIL + "=?", new String[]{email.trim().toLowerCase()}, null, null, null);
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        return exists;
    }

    public long registerUser(String fullName, String email, String password) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_USER_NAME, fullName.trim());
        values.put(COL_USER_EMAIL, email.trim().toLowerCase());
        values.put(COL_USER_PASSWORD, password);
        return db.insert(TABLE_USERS, null, values);
    }

    public Cursor loginUser(String email, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.query(TABLE_USERS, new String[]{COL_USER_ID, COL_USER_NAME, COL_USER_EMAIL},
                COL_USER_EMAIL + "=? AND " + COL_USER_PASSWORD + "=?",
                new String[]{email.trim().toLowerCase(), password}, null, null, null);
    }

    public boolean updateUserProfile(int userId, String fullName, String email, String newPassword) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_USER_NAME, fullName.trim());
        values.put(COL_USER_EMAIL, email.trim().toLowerCase());
        if (newPassword != null && !newPassword.isEmpty()) {
            values.put(COL_USER_PASSWORD, newPassword);
        }
        return db.update(TABLE_USERS, values, COL_USER_ID + "=?", new String[]{String.valueOf(userId)}) > 0;
    }

    // PETS
    public long addPet(int userId, String name, String type, String breed,
                       String age, String gender, String weight, String ownerName, String notes) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_PET_USER_ID, userId);
        values.put(COL_PET_NAME, name);
        values.put(COL_PET_TYPE, type);
        values.put(COL_PET_BREED, breed);
        values.put(COL_PET_AGE, age);
        values.put(COL_PET_GENDER, gender);
        values.put(COL_PET_WEIGHT, weight);
        values.put(COL_PET_OWNER, ownerName);
        values.put(COL_PET_NOTES, notes);
        return db.insert(TABLE_PETS, null, values);
    }

    public boolean updatePet(int petId, String name, String type, String breed,
                             String age, String gender, String weight, String ownerName, String notes) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_PET_NAME, name);
        values.put(COL_PET_TYPE, type);
        values.put(COL_PET_BREED, breed);
        values.put(COL_PET_AGE, age);
        values.put(COL_PET_GENDER, gender);
        values.put(COL_PET_WEIGHT, weight);
        values.put(COL_PET_OWNER, ownerName);
        values.put(COL_PET_NOTES, notes);
        return db.update(TABLE_PETS, values, COL_PET_ID + "=?", new String[]{String.valueOf(petId)}) > 0;
    }

    public boolean deletePet(int petId) {
        SQLiteDatabase db = this.getWritableDatabase();
        return db.delete(TABLE_PETS, COL_PET_ID + "=?", new String[]{String.valueOf(petId)}) > 0;
    }

    public Pet getPetById(int petId) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.query(TABLE_PETS, null, COL_PET_ID + "=?", new String[]{String.valueOf(petId)}, null, null, null);
        Pet pet = null;
        if (c.moveToFirst()) {
            pet = new Pet(
                    c.getInt(c.getColumnIndexOrThrow(COL_PET_ID)),
                    c.getInt(c.getColumnIndexOrThrow(COL_PET_USER_ID)),
                    c.getString(c.getColumnIndexOrThrow(COL_PET_NAME)),
                    c.getString(c.getColumnIndexOrThrow(COL_PET_TYPE)),
                    c.getString(c.getColumnIndexOrThrow(COL_PET_BREED)),
                    c.getString(c.getColumnIndexOrThrow(COL_PET_AGE)),
                    c.getString(c.getColumnIndexOrThrow(COL_PET_GENDER)),
                    c.getString(c.getColumnIndexOrThrow(COL_PET_WEIGHT)),
                    c.getString(c.getColumnIndexOrThrow(COL_PET_OWNER)),
                    c.getString(c.getColumnIndexOrThrow(COL_PET_NOTES))
            );
        }
        c.close();
        return pet;
    }

    public List<Pet> getPetsByUser(int userId, String searchQuery) {
        List<Pet> petList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        String selection = COL_PET_USER_ID + "=?";
        String[] selectionArgs;

        if (searchQuery != null && !searchQuery.trim().isEmpty()) {
            selection += " AND " + COL_PET_NAME + " LIKE ?";
            selectionArgs = new String[]{String.valueOf(userId), "%" + searchQuery.trim() + "%"};
        } else {
            selectionArgs = new String[]{String.valueOf(userId)};
        }

        Cursor c = db.query(TABLE_PETS, null, selection, selectionArgs, null, null, COL_PET_ID + " DESC");
        while (c.moveToNext()) {
            petList.add(new Pet(
                    c.getInt(c.getColumnIndexOrThrow(COL_PET_ID)),
                    c.getInt(c.getColumnIndexOrThrow(COL_PET_USER_ID)),
                    c.getString(c.getColumnIndexOrThrow(COL_PET_NAME)),
                    c.getString(c.getColumnIndexOrThrow(COL_PET_TYPE)),
                    c.getString(c.getColumnIndexOrThrow(COL_PET_BREED)),
                    c.getString(c.getColumnIndexOrThrow(COL_PET_AGE)),
                    c.getString(c.getColumnIndexOrThrow(COL_PET_GENDER)),
                    c.getString(c.getColumnIndexOrThrow(COL_PET_WEIGHT)),
                    c.getString(c.getColumnIndexOrThrow(COL_PET_OWNER)),
                    c.getString(c.getColumnIndexOrThrow(COL_PET_NOTES))
            ));
        }
        c.close();
        return petList;
    }

    // VACCINATIONS
    public long addVaccination(int userId, int petId, String petName, String vaccineName, String vacDate, String nextVacDate) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_VAC_USER_ID, userId);
        values.put(COL_VAC_PET_ID, petId);
        values.put(COL_VAC_PET_NAME, petName);
        values.put(COL_VAC_NAME, vaccineName);
        values.put(COL_VAC_DATE, vacDate);
        values.put(COL_VAC_NEXT_DATE, nextVacDate);
        return db.insert(TABLE_VACCINATIONS, null, values);
    }

    public boolean updateVaccination(int vacId, int petId, String petName, String vaccineName, String vacDate, String nextVacDate) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_VAC_PET_ID, petId);
        values.put(COL_VAC_PET_NAME, petName);
        values.put(COL_VAC_NAME, vaccineName);
        values.put(COL_VAC_DATE, vacDate);
        values.put(COL_VAC_NEXT_DATE, nextVacDate);
        return db.update(TABLE_VACCINATIONS, values, COL_VAC_ID + "=?", new String[]{String.valueOf(vacId)}) > 0;
    }

    public boolean deleteVaccination(int vacId) {
        SQLiteDatabase db = this.getWritableDatabase();
        return db.delete(TABLE_VACCINATIONS, COL_VAC_ID + "=?", new String[]{String.valueOf(vacId)}) > 0;
    }

    public List<Vaccination> getVaccinationsByUser(int userId) {
        List<Vaccination> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.query(TABLE_VACCINATIONS, null, COL_VAC_USER_ID + "=?",
                new String[]{String.valueOf(userId)}, null, null, COL_VAC_NEXT_DATE + " ASC");
        while (c.moveToNext()) {
            list.add(new Vaccination(
                    c.getInt(c.getColumnIndexOrThrow(COL_VAC_ID)),
                    c.getInt(c.getColumnIndexOrThrow(COL_VAC_USER_ID)),
                    c.getInt(c.getColumnIndexOrThrow(COL_VAC_PET_ID)),
                    c.getString(c.getColumnIndexOrThrow(COL_VAC_PET_NAME)),
                    c.getString(c.getColumnIndexOrThrow(COL_VAC_NAME)),
                    c.getString(c.getColumnIndexOrThrow(COL_VAC_DATE)),
                    c.getString(c.getColumnIndexOrThrow(COL_VAC_NEXT_DATE))
            ));
        }
        c.close();
        return list;
    }

    // MEDICINES
    public long addMedicine(int userId, int petId, String petName, String medName,
                            String dosage, String startDate, String endDate, String instructions) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_MED_USER_ID, userId);
        values.put(COL_MED_PET_ID, petId);
        values.put(COL_MED_PET_NAME, petName);
        values.put(COL_MED_NAME, medName);
        values.put(COL_MED_DOSAGE, dosage);
        values.put(COL_MED_START, startDate);
        values.put(COL_MED_END, endDate);
        values.put(COL_MED_INSTRUCTIONS, instructions);
        return db.insert(TABLE_MEDICINES, null, values);
    }

    public boolean updateMedicine(int medId, int petId, String petName, String medName,
                                  String dosage, String startDate, String endDate, String instructions) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_MED_PET_ID, petId);
        values.put(COL_MED_PET_NAME, petName);
        values.put(COL_MED_NAME, medName);
        values.put(COL_MED_DOSAGE, dosage);
        values.put(COL_MED_START, startDate);
        values.put(COL_MED_END, endDate);
        values.put(COL_MED_INSTRUCTIONS, instructions);
        return db.update(TABLE_MEDICINES, values, COL_MED_ID + "=?", new String[]{String.valueOf(medId)}) > 0;
    }

    public boolean deleteMedicine(int medId) {
        SQLiteDatabase db = this.getWritableDatabase();
        return db.delete(TABLE_MEDICINES, COL_MED_ID + "=?", new String[]{String.valueOf(medId)}) > 0;
    }

    public List<Medicine> getMedicinesByUser(int userId) {
        List<Medicine> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.query(TABLE_MEDICINES, null, COL_MED_USER_ID + "=?",
                new String[]{String.valueOf(userId)}, null, null, COL_MED_ID + " DESC");
        while (c.moveToNext()) {
            list.add(new Medicine(
                    c.getInt(c.getColumnIndexOrThrow(COL_MED_ID)),
                    c.getInt(c.getColumnIndexOrThrow(COL_MED_USER_ID)),
                    c.getInt(c.getColumnIndexOrThrow(COL_MED_PET_ID)),
                    c.getString(c.getColumnIndexOrThrow(COL_MED_PET_NAME)),
                    c.getString(c.getColumnIndexOrThrow(COL_MED_NAME)),
                    c.getString(c.getColumnIndexOrThrow(COL_MED_DOSAGE)),
                    c.getString(c.getColumnIndexOrThrow(COL_MED_START)),
                    c.getString(c.getColumnIndexOrThrow(COL_MED_END)),
                    c.getString(c.getColumnIndexOrThrow(COL_MED_INSTRUCTIONS))
            ));
        }
        c.close();
        return list;
    }

    // APPOINTMENTS
    public long addAppointment(int userId, int petId, String petName, String vetName,
                               String clinicName, String date, String time, String reason, String status) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_APP_USER_ID, userId);
        values.put(COL_APP_PET_ID, petId);
        values.put(COL_APP_PET_NAME, petName);
        values.put(COL_APP_VET, vetName);
        values.put(COL_APP_CLINIC, clinicName);
        values.put(COL_APP_DATE, date);
        values.put(COL_APP_TIME, time);
        values.put(COL_APP_REASON, reason);
        values.put(COL_APP_STATUS, status);
        return db.insert(TABLE_APPOINTMENTS, null, values);
    }

    public boolean updateAppointment(int appId, int petId, String petName, String vetName,
                                     String clinicName, String date, String time, String reason, String status) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_APP_PET_ID, petId);
        values.put(COL_APP_PET_NAME, petName);
        values.put(COL_APP_VET, vetName);
        values.put(COL_APP_CLINIC, clinicName);
        values.put(COL_APP_DATE, date);
        values.put(COL_APP_TIME, time);
        values.put(COL_APP_REASON, reason);
        values.put(COL_APP_STATUS, status);
        return db.update(TABLE_APPOINTMENTS, values, COL_APP_ID + "=?", new String[]{String.valueOf(appId)}) > 0;
    }

    public boolean deleteAppointment(int appId) {
        SQLiteDatabase db = this.getWritableDatabase();
        return db.delete(TABLE_APPOINTMENTS, COL_APP_ID + "=?", new String[]{String.valueOf(appId)}) > 0;
    }

    public List<Appointment> getAppointmentsByUser(int userId) {
        List<Appointment> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.query(TABLE_APPOINTMENTS, null, COL_APP_USER_ID + "=?",
                new String[]{String.valueOf(userId)}, null, null, COL_APP_DATE + " ASC");
        while (c.moveToNext()) {
            list.add(new Appointment(
                    c.getInt(c.getColumnIndexOrThrow(COL_APP_ID)),
                    c.getInt(c.getColumnIndexOrThrow(COL_APP_USER_ID)),
                    c.getInt(c.getColumnIndexOrThrow(COL_APP_PET_ID)),
                    c.getString(c.getColumnIndexOrThrow(COL_APP_PET_NAME)),
                    c.getString(c.getColumnIndexOrThrow(COL_APP_VET)),
                    c.getString(c.getColumnIndexOrThrow(COL_APP_CLINIC)),
                    c.getString(c.getColumnIndexOrThrow(COL_APP_DATE)),
                    c.getString(c.getColumnIndexOrThrow(COL_APP_TIME)),
                    c.getString(c.getColumnIndexOrThrow(COL_APP_REASON)),
                    c.getString(c.getColumnIndexOrThrow(COL_APP_STATUS))
            ));
        }
        c.close();
        return list;
    }

    // COUNTS
    public int getCountForUser(String tableName, int userId) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT COUNT(*) FROM " + tableName + " WHERE user_id=?",
                new String[]{String.valueOf(userId)});
        int count = 0;
        if (c.moveToFirst()) count = c.getInt(0);
        c.close();
        return count;
    }

    public int getUpcomingAppointmentsCount(int userId) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT COUNT(*) FROM " + TABLE_APPOINTMENTS +
                        " WHERE user_id=? AND status='Upcoming'",
                new String[]{String.valueOf(userId)});
        int count = 0;
        if (c.moveToFirst()) count = c.getInt(0);
        c.close();
        return count;
    }
}