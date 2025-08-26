package com.guvi.hospitalManagement.Repository;

import com.guvi.hospitalManagement.Entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment,Integer> {
    List<Appointment> findAllByUser_Id(Integer userId);
}
