package com.hospital.Entity;

import java.time.LocalTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Doctor {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	 private String name;
	  private String specialization;
	  private LocalTime availableFrom;
	  private LocalTime availableTo;
	  public String getName() {
		return name;
	  }
	  public void setName(String name) {
		this.name = name;
	  }
	  public String getSpecialization() {
		return specialization;
	  }
	  public void setSpecialization(String specialization) {
		this.specialization = specialization;
	  }
	  public LocalTime getAvailableFrom() {
		return availableFrom;
	  }
	  public void setAvailableFrom(LocalTime availableFrom) {
		this.availableFrom = availableFrom;
	  }
	  public LocalTime getAvailableTo() {
		return availableTo;
	  }
	  public void setAvailableTo(LocalTime availableTo) {
		this.availableTo = availableTo;
	  }
}


