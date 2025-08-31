package com.patientmanagement.contoller;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.patientmanagement.dto.PatientDTO;
import com.patientmanagement.dto.PatientRequestDto;
import com.patientmanagement.dto.validators.CreatePatientValidationGroup;
import com.patientmanagement.service.PatientService;

import jakarta.validation.Valid;
import jakarta.validation.groups.Default;

@RestController
@RequestMapping("/patient")
public class PatientController {

	@Autowired
	public PatientService patientService;

	@GetMapping("/")
	public ResponseEntity<List<PatientDTO>> getpatients() {
		return ResponseEntity.ok().body(patientService.getpatients());
	}

	@PostMapping("/create")
	public ResponseEntity<String> createPatients(@Validated({ Default.class,
			CreatePatientValidationGroup.class }) @RequestBody List<PatientRequestDto> patient) {
		return ResponseEntity.ok().body(patientService.createPatients(patient));
	}

	@PutMapping("/update/{id}")
	public ResponseEntity<PatientDTO> updatePatient(@PathVariable UUID id,
			@Validated({ Default.class }) @RequestBody PatientRequestDto patient) {
		return ResponseEntity.ok().body(patientService.updatePatient(patient, id));
	}

	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> deletePatient(@PathVariable UUID id) {
		patientService.deletePatient(id);
		//return ResponseEntity.noContent().build();
		return ResponseEntity.ok().body("Deleted Succesfully");
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<PatientDTO> getPatient(@PathVariable UUID id){
		return ResponseEntity.ok().body(patientService.getPatient(id));
	}

}
