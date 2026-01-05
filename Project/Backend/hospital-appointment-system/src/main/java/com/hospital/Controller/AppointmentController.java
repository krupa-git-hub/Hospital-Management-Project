package com.hospital.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hospital.Entity.Appointment;
import com.hospital.Repo.AppointmentRepo;

@RestController
@RequestMapping("/appointments")
@CrossOrigin("*")
public class AppointmentController {

  @Autowired
  private AppointmentRepo repo;

  @PostMapping
  public Appointment book(@RequestBody Appointment a) {
    a.setStatus("PENDING");
    return repo.save(a);
  }

  @GetMapping
  public List<Appointment> all() {
    return repo.findAll();
  }
}
