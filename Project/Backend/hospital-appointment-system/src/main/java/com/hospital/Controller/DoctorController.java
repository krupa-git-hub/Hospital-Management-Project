package com.hospital.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hospital.Entity.Doctor;
import com.hospital.Repo.DoctorRepo;

@RestController
@RequestMapping("/doctors")

@CrossOrigin(origins = "http://localhost:3000")
public class DoctorController {

  @Autowired
  private DoctorRepo doctorRepo;

 
  
  
  @GetMapping
  public List<Doctor> getAllDoctors() {
    return doctorRepo.findAll();
  }
  @PostMapping
  public Doctor addDoctor(@RequestBody Doctor doctor) {
      return doctorRepo.save(doctor);
  }

}

