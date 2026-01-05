package com.hospital.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hospital.Entity.Doctor;

public interface DoctorRepo extends JpaRepository<Doctor, Long> { 

}
