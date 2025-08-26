package com.guvi.hospitalManagement.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


import java.time.LocalTime;

@Entity
@Table(name = "Doctors")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Doctor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "doctorId")
    private int doctorId;
    @ManyToOne
    @JoinColumn(name = "userId")
    private  User user;
    @Column(name = "doctorName")
    private String doctorName;
    @Column(name = "specialization")
    private String specialization;
    @Column(name = "consultationFee")
    private double consultationFee;
    @Column(name = "availableSlot")
    private String availableSlot;
    @Column(name = "availableTime")
    private String availableTime;

}
