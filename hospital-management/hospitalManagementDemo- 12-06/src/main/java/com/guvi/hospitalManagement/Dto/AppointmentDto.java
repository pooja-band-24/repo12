package com.guvi.hospitalManagement.Dto;

import com.guvi.hospitalManagement.Entity.Doctor;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

import java.time.LocalDate;

public class AppointmentDto {
    private int appointmentId;


    private Doctor doctor;

    private String doctor_name;

    private LocalDate appointmentDate;

    private String MedicalReason;

    public AppointmentDto(int appointmentId, Doctor doctor, String doctor_name, LocalDate appointmentDate, String medicalReason) {
        this.appointmentId = appointmentId;
        this.doctor = doctor;
        this.doctor_name = doctor_name;
        this.appointmentDate = appointmentDate;
        MedicalReason = medicalReason;
    }

    public int getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(int appointmentId) {
        this.appointmentId = appointmentId;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public void setDoctor(Doctor doctor) {
        this.doctor = doctor;
    }

    public String getDoctor_name() {
        return doctor_name;
    }

    public void setDoctor_name(String doctor_name) {
        this.doctor_name = doctor_name;
    }

    public LocalDate getAppointmentDate() {
        return appointmentDate;
    }

    public void setAppointmentDate(LocalDate appointmentDate) {
        this.appointmentDate = appointmentDate;
    }

    public String getMedicalReason() {
        return MedicalReason;
    }

    public void setMedicalReason(String medicalReason) {
        MedicalReason = medicalReason;
    }
}
