package com.hospital.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hospital.Entity.Patient;
import com.hospital.Repo.PatientRepo;

@RestController
@RequestMapping("/patients")
@CrossOrigin("*")
public class PatientController {

  @Autowired
  private PatientRepo repo;

  @PostMapping
  public Patient save(@RequestBody Patient p) {
    return repo.save(p);
  }

  @GetMapping
  public List<Patient> getAll() {
    return repo.findAll();
  }
}
