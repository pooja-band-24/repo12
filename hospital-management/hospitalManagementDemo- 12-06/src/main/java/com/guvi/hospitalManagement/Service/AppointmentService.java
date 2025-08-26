package com.guvi.hospitalManagement.Service;

import com.guvi.hospitalManagement.Entity.Role;
import com.guvi.hospitalManagement.Repository.AppointmentRepository;
import com.guvi.hospitalManagement.Entity.Appointment;
import com.guvi.hospitalManagement.Repository.RoleRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AppointmentService {

    @Autowired
    private AppointmentRepository AppointmentRepo;
    @Autowired
    private RoleRepository roleRepository;

    public List<Appointment> DisplayAll(HttpSession session){
        Integer userId= (Integer) session.getAttribute("userId");
        Optional<Role> role= roleRepository.findByUser_Id (userId);
        System.out.println("Role is======"+role.get().getName());
        if(role.isPresent()){
            if ("USER".equalsIgnoreCase(role.get().getName())) {
                System.out.println("in IF------");
            return  AppointmentRepo.findAllByUser_Id(userId);
            }
        }
        return AppointmentRepo.findAll();
    }

    public void addAppointment(Appointment appointment){
        AppointmentRepo.save(appointment);
    }

}
