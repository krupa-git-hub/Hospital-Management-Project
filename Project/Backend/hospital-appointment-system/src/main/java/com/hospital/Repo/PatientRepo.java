package com.hospital.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hospital.Entity.Patient;

public interface PatientRepo extends JpaRepository<Patient, Long> {

}
