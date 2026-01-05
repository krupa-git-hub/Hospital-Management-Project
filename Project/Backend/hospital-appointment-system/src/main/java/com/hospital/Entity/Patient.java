package com.hospital.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Patient {
	
	 @Id
	  @GeneratedValue(strategy = GenerationType.IDENTITY)
	  private Long id;

	  private String name;
	  private String email;
	  private int age;
	  private String gender;
	  private int number;
	  
	  public String getName() {
		return name;
	  }
	  public void setName(String name) {
		this.name = name;
	  }
	  public String getEmail() {
		return email;
	  }
	  public void setEmail(String email) {
		this.email = email;
	  }
	  
	  
	  public int getAge() {
		return age;
	  }
	  public void setAge(int age) {
		this.age = age;
	  }
	  public String getGender() {
		return gender;
	  }
	  public void setGender(String gender) {
		this.gender = gender;
	  }
	  public int getNumber() {
		return number;
	  }
	  public void setNumber(int number) {
		this.number = number;
	  }

}




