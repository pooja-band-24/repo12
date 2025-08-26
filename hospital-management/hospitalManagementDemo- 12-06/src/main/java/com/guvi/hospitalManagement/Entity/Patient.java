package com.guvi.hospitalManagement.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

@Entity
@Table(name = "patient")

public class Patient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "patient_id")
    private int patientId;

 @NotBlank(message = "Name is mandatory")
 @Size(min = 2, max = 100, message = "Name must be between 2 and 100 characters")
 @Column(name = "name")
 private String name;

 @Email(message = "Email should be valid")
 @NotBlank(message = "Email is mandatory")
 private String email;

 @Min(value = 0, message = "Age must be non-negative")
 @Max(value = 150, message = "Age must be realistic")
 private int age;

 @NotBlank(message = "Gender is mandatory")
 private String gender;

 @Past(message = "Date of birth must be in the past")
 private LocalDate dateOfBirth;
 @NotBlank(message = "Address is mandatory")
 private String address;
 @NotBlank(message = "City is mandatory")
 private String city;
 @NotBlank(message = "State is mandatory")
 private String state;
 @Pattern(regexp = "\\d{5,6}", message = "Zip code must be 5 or 6 digits")
 private String zipCode;

 @NotBlank(message = "Blood group is mandatory")
 private String bloodGroup;
 @NotBlank(message = "Emergency contact is mandatory")
 @Pattern(regexp = "\\d{10}", message = "Emergency contact must be a 10-digit number")
 private String emergencyContact;

 private String insuranceProvider;

 private String insuranceNumber;

 private LocalDate registrationDate = LocalDate.now();
    @ManyToOne
    @JoinColumn(name = "userId", nullable = false)
    private User user;

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public int getPatientId() {
        return patientId;
    }

    public void setPatientId(int patientId) {
        this.patientId = patientId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public @Email String getEmail() {
        return email;
    }

    public void setEmail(@Email String email) {
        this.email = email;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public @Past LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(@Past LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getZipCode() {
        return zipCode;
    }

    public void setZipCode(String zipCode) {
        this.zipCode = zipCode;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public void setBloodGroup(String bloodGroup) {
        this.bloodGroup = bloodGroup;
    }

    public String getEmergencyContact() {
        return emergencyContact;
    }

    public void setEmergencyContact(String emergencyContact) {
        this.emergencyContact = emergencyContact;
    }

    public String getInsuranceProvider() {
        return insuranceProvider;
    }

    public void setInsuranceProvider(String insuranceProvider) {
        this.insuranceProvider = insuranceProvider;
    }

    public String getInsuranceNumber() {
        return insuranceNumber;
    }

    public void setInsuranceNumber(String insuranceNumber) {
        this.insuranceNumber = insuranceNumber;
    }

    public LocalDate getRegistrationDate() {
        return registrationDate;
    }

    public void setRegistrationDate(LocalDate registrationDate) {
        this.registrationDate = registrationDate;
    }
}
