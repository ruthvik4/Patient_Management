package com.patientmanagement.dto;

import java.time.LocalDate;
import java.util.UUID;

import com.patientmanagement.dto.validators.CreatePatientValidationGroup;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class PatientRequestDto {
	
	@NotBlank(message = "Name cannot be empty")
	@Size(max = 100,message="Name Cannot Exceed 100")
	private String name;	
	@NotBlank(message = "Email Cannot be Empty")
	@Email(message = "Email Should be Valid")
	private String email;
	@NotBlank(message = "Address Cannot be Empty")
	private String address;
	@NotBlank(groups = CreatePatientValidationGroup.class,message = "Registered Date Cannot be Empty")
	private String registeredDate;
	@NotNull(message = "DOB Cannot be Empty")
	private String dateOfBirth;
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
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getRegisteredDate() {
		return registeredDate;
	}
	public void setRegisteredDate(String registeredDate) {
		this.registeredDate = registeredDate;
	}
	public String getDateOfBirth() {
		return dateOfBirth;
	}
	public void setDateOfBirth(String dateOfBirth) {
		this.dateOfBirth = dateOfBirth;
	}
	
}
