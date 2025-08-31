package com.patientmanagement.kafka;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;


import com.patientmanagement.model.PatientModel;

import patient.events.PatientEvent;

@Service
public class KafkaProducer {
	// to define message type and send them
	private KafkaTemplate<String, byte []> kafkaTemplate;
	private static final Logger log = LoggerFactory.getLogger(KafkaProducer.class);

	// adding the dependency service
	public KafkaProducer(KafkaTemplate<String,byte []> kafkaTemplate) {
		this.kafkaTemplate = kafkaTemplate;
	}

	public void sendEvent(PatientModel patient) {
		PatientEvent event = PatientEvent.newBuilder().setPatientId(patient.getId().toString())
				.setEmail(patient.getEmail()).setName(patient.getName()).setEventType("PATIENT_CREATED").build();

		try {
			kafkaTemplate.send("patient", event.toByteArray());
		} catch (Exception e) {
			log.error("Error Sending PatientCreated Event : {}", event);
		}
	}
}
