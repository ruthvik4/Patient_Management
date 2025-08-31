package com.patientmanagement.service;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.patientmanagement.dto.PatientDTO;
import com.patientmanagement.dto.PatientRequestDto;
import com.patientmanagement.exception.EmailAlreadyExistsException;
import com.patientmanagement.exception.PatientNotFoundException;
import com.patientmanagement.grpc.BillingServiceClient;
import com.patientmanagement.kafka.KafkaProducer;
import com.patientmanagement.mapper.PatientMapper;
import com.patientmanagement.model.PatientModel;
import com.patientmanagement.repository.PatientRepository;

@Service
public class PatientService {

	private final PatientRepository patientRepo;
	private final BillingServiceClient billingServiceGrpcClient;
	private final KafkaProducer kafkaProducer;
	
	public PatientService(PatientRepository patientRepo,BillingServiceClient billingServiceGrpcClient, KafkaProducer kafkaProducer ) {
		this.patientRepo = patientRepo;
		this.billingServiceGrpcClient = billingServiceGrpcClient;
		this.kafkaProducer = kafkaProducer;
	}

	public List<PatientDTO> getpatients() {
		// return patientRepo.findAll();
		List<PatientModel> patients = patientRepo.findAll();
		// we need to convert that entity to response dto using mapper concept

		List<PatientDTO> patientResponseDTO = patients.stream().map(patient -> PatientMapper.toDTO(patient)).toList();
		// map(patient -> PatientMapper.toDTO(patient)) can be replaced to
		// map(PatientMapper :: toDTO) its called lambda function
		return patientResponseDTO;
	}

	public String createPatients(List<PatientRequestDto> patient) {
		for (PatientRequestDto pt : patient) {

			if (patientRepo.existsByEmail(pt.getEmail())) {
				throw new EmailAlreadyExistsException("Email already exists");
			}
		}
		List<PatientModel> patients = patient.stream().map(PatientMapper::toEntity).toList();
		patientRepo.saveAll(patients);
		// patientRepo.saveAll(null)
		//creating a billing account
		for (PatientModel p : patients) {
		    billingServiceGrpcClient.createBillingAccount(
		        p.getId().toString(),         // Assuming ID is UUID or Long, converted to String
		        p.getName(),                  // Replace with actual getter
		        p.getEmail()                  // Replace with actual getter
		    );

			kafkaProducer.sendEvent(p);
		}
		
		return "Saved";
	}

	public PatientDTO updatePatient(PatientRequestDto patient, UUID id) {

		PatientModel pt = patientRepo.findById(id)
				.orElseThrow(() -> new PatientNotFoundException("Patient Does not exists with : " + id));
//calling create method to update

		if (patientRepo.existsByEmailAndIdNot(pt.getEmail(), id)) {
			throw new EmailAlreadyExistsException("This Email  already exists");
		}
		
		pt.setName(patient.getName());
		pt.setAddress(patient.getAddress());
		pt.setDateOfBirth(LocalDate.parse(patient.getDateOfBirth()));
		pt.setEmail(patient.getEmail());

		patientRepo.save(pt);
		return PatientMapper.toDTO(pt);
	}
	
	public void deletePatient(UUID id) {
		
		PatientModel pt = 	patientRepo.findById(id)
				.orElseThrow(() -> new PatientNotFoundException("Patient Does not exists with : " + id));
		
		patientRepo.deleteById(id);
	}

	public  PatientDTO getPatient(UUID id) {
		// TODO Auto-generated method stub
		PatientModel patient = patientRepo.findById(id).orElseThrow(() -> new PatientNotFoundException("Patient Does not exists with : " + id));
		PatientDTO p  = PatientMapper.toDTO(patient);
		return p;
	}
}
