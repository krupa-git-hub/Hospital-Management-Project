package com.hospital.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hospital.Entity.Patient;
import com.hospital.Repo.PatientRepo;

@Service
public class PatientService {

    @Autowired
    private PatientRepo patientRepo;

    
    public Patient registerPatient(Patient patient) {
        return patientRepo.save(patient);
    }

    
    public List<Patient> getAllPatients() {
        return patientRepo.findAll();
    }
}
