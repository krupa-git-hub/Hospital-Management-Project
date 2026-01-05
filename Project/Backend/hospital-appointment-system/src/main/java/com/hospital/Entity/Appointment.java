package com.hospital.Entity;

import java.time.LocalDate;
import java.time.LocalTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Appointment {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private LocalDate appointmentDate;
  private LocalTime appointmentTime;
  private String status;

  @ManyToOne
  private Patient patient;

  @ManyToOne
  private Doctor doctor;

  public LocalDate getAppointmentDate() {
	return appointmentDate;
  }

  public void setAppointmentDate(LocalDate appointmentDate) {
	this.appointmentDate = appointmentDate;
  }

  public LocalTime getAppointmentTime() {
	return appointmentTime;
  }

  public void setAppointmentTime(LocalTime appointmentTime) {
	this.appointmentTime = appointmentTime;
  }

  public String getStatus() {
	return status;
  }

  public void setStatus(String status) {
	this.status = status;
  }
}
