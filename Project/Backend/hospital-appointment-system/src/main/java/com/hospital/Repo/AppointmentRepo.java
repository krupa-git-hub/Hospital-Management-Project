package com.hospital.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hospital.Entity.Appointment;

public interface AppointmentRepo extends JpaRepository<Appointment, Long> {

}
