package com.guvi.hospitalManagement.Controller;

import com.guvi.hospitalManagement.Entity.Appointment;
import com.guvi.hospitalManagement.Entity.Doctor;
import com.guvi.hospitalManagement.Service.DoctorService;
import com.guvi.hospitalManagement.Service.PatientService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.List;
import java.util.Optional;

@Controller
@Tag(name = "Doctor Management System", description = "APIs for managing doctors")
public class DoctorController {

    @Autowired
    private DoctorService doctorService;
    @Autowired
    PatientService patientService;
    @Operation(summary = "View all doctors")
    @GetMapping("/displayDoctor")

    public String displayAllDoctor(Model model){
        System.out.println("in Doctorn Controller-----------");
        List<Doctor> doctors = doctorService.displayAll();
        model.addAttribute("doctor",doctors);
        return "viewDoctors";
    }
    @Operation(summary = "Get booking form for a doctor")
    @GetMapping("/doctorBook/{id}")

    public String getBookForm(@PathVariable(value = "id") int id, Model model, HttpSession session){

        //Optional<Doctor> doctors = doctorService.findDoctorById(id);
System.out.println("in doctorBook-------");
        Doctor doctors = doctorService.findDoctorById(id)
       .orElseThrow(() -> new RuntimeException("Doctor not found"));
        Integer user = (Integer) session.getAttribute("userId");
        Appointment appointment = new Appointment();  // ✅ Create an appointment object
        appointment.setDoctor(doctors);

        model.addAttribute("patients", patientService.getAllPatients(user));
        model.addAttribute("doctor",doctors);
        model.addAttribute("appointment", appointment);
        return "bookAppointment";
    }

}
