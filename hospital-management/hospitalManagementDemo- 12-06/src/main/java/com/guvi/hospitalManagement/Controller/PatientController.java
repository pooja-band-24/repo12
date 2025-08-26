package com.guvi.hospitalManagement.Controller;

import com.guvi.hospitalManagement.Entity.Patient;
import com.guvi.hospitalManagement.Entity.User;
import com.guvi.hospitalManagement.Exception.UserAlreadyExistsException;
import com.guvi.hospitalManagement.Repository.UserRepository;
import com.guvi.hospitalManagement.Service.PatientService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.Optional;


@Controller
public class PatientController {

    @Autowired
    PatientService patientService;
    @Autowired
    UserRepository userRepository;

    @Operation(summary = "View the Patient form")
    @GetMapping("/patientForm")
    public String registerForm(Model model, HttpSession session) {
                model.addAttribute("patient", new Patient());
        return "patientForm";
    }

    @Operation(summary = "Register a new Patient")
    @PostMapping("/patients/register")
    public String saveUser(@Valid @ModelAttribute Patient patient,HttpSession session,  BindingResult result, Model model) {


        if (result.hasErrors()) {
          return "patient-form";
        }
        Integer user = (Integer) session.getAttribute("userId");
        Optional<User> userinfo= userRepository.findById(user);
        patient.setUser(userinfo.get());


        System.out.println("USer id in patient controller is ------"+user);

        Patient patientInfo = patientService.savePatient(patient);

        if (patientInfo != null) {
            session.setAttribute("msg", "Register successfully");
        }
        return "home";
    }

}
            //return "redirect:/register";



