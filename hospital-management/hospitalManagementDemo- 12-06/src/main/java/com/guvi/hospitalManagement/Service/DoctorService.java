package com.guvi.hospitalManagement.Service;

import com.guvi.hospitalManagement.Repository.DoctorRepository;
import com.guvi.hospitalManagement.Entity.Doctor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DoctorService {

    @Autowired
    private DoctorRepository doctorRepo;


    public List<Doctor> displayAll(){

        return doctorRepo.findAll();
    }


    public Optional<Doctor> findDoctorById(int id) {
        return doctorRepo.findById(id);
         /*Doctor doctorid = doctorRepo.findById(id);
         System.out.println("Doctot id====="+doctorid);
        if(doctorid.isPresent()){
            return Optional.of(doctorid.get());
        }else{
            throw new RuntimeException("Doctor not found with id: " + id);
        }*/
    }

}
