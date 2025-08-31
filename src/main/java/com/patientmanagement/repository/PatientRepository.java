package com.patientmanagement.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.patientmanagement.dto.PatientDTO;
import com.patientmanagement.dto.PatientRequestDto;
import com.patientmanagement.model.PatientModel;

@Repository
public interface PatientRepository extends JpaRepository<PatientModel, UUID> {

	//public void saveAll(List<PatientRequestDto> patient);
		boolean existsByEmail(String email);
		boolean existsByEmailAndIdNot(String email,UUID id);
}
