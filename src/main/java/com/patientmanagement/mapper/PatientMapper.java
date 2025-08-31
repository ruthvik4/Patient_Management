package com.patientmanagement.mapper;

import java.time.LocalDate;

import com.patientmanagement.dto.PatientDTO;
import com.patientmanagement.dto.PatientRequestDto;
import com.patientmanagement.model.PatientModel;

public class PatientMapper {
//Converting Entity to DTO
	public static PatientDTO toDTO (PatientModel patientModel) {
		PatientDTO patientDto = new PatientDTO();
		patientDto.setId(patientModel.getId().toString());
		patientDto.setAddress(patientModel.getAddress());
		patientDto.setDateofBirth(patientModel.getDateOfBirth().toString());
		patientDto.setEmail(patientModel.getEmail());
		patientDto.setName(patientModel.getName());
		return patientDto;
	}
	
	public static PatientModel toEntity(PatientRequestDto patientRequestDTO) {
		
		PatientModel patient = new PatientModel();
		patient.setAddress(patientRequestDTO.getAddress());
		patient.setEmail(patientRequestDTO.getEmail());
		patient.setDateOfBirth(LocalDate.parse(patientRequestDTO.getDateOfBirth()));
		patient.setName(patientRequestDTO.getName());
		patient.setRegisteredDate(LocalDate.parse(patientRequestDTO.getRegisteredDate()));
		return patient;
	}
}
