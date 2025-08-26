package com.guvi.hospitalManagement.Service;

import com.guvi.hospitalManagement.Entity.Patient;
import com.guvi.hospitalManagement.Repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class PatientService {
    @Autowired
    PatientRepository repository;

    public Patient savePatient(Patient patient) {
        return  repository.save(patient);
    }

    public List<Patient> getAllPatients(Integer user) {
        return repository.findAllByUserId(user);
    }

    public Optional<Patient> findPatientById(int patientId) {
        return repository.findById(patientId);

    }
}
