package com.guvi.hospitalManagement.Dto;

public class MedicationDto {
    private int Id;

    private String MedicineName;

    private String dosage;

    private int Quantity;

    public MedicationDto(int id, String medicineName, String dosage, int quantity) {
        Id = id;
        MedicineName = medicineName;
        this.dosage = dosage;
        Quantity = quantity;
    }

    public int getId() {
        return Id;
    }

    public void setId(int id) {
        Id = id;
    }

    public String getMedicineName() {
        return MedicineName;
    }

    public void setMedicineName(String medicineName) {
        MedicineName = medicineName;
    }

    public String getDosage() {
        return dosage;
    }

    public void setDosage(String dosage) {
        this.dosage = dosage;
    }

    public int getQuantity() {
        return Quantity;
    }

    public void setQuantity(int quantity) {
        Quantity = quantity;
    }
}
