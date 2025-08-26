package com.guvi.hospitalManagement.Repository;

import com.guvi.hospitalManagement.Entity.Patient;
import com.guvi.hospitalManagement.Entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface PatientRepository extends JpaRepository<Patient, Integer> {

   // List<Patient> findAllByUser_Id( Integer userId);
   @Query("SELECT p FROM Patient p WHERE p.user.id = :userId")
   List<Patient> findAllByUserId(@Param("userId") Integer userId);

}
