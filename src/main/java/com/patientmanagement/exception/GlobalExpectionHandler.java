package com.patientmanagement.exception;

import java.util.HashMap;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.method.annotation.HandlerMethodValidationException;

@ControllerAdvice
public class GlobalExpectionHandler {

	  private static final Logger log = LoggerFactory.getLogger(
			  GlobalExpectionHandler.class);
	  
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, String>> handleValidationException(MethodArgumentNotValidException ex) {
		Map<String, String> errors = new HashMap<>();

		ex.getBindingResult().getFieldErrors().forEach(error -> errors.put(error.getField(), error.getDefaultMessage()));
		
		return ResponseEntity.badRequest().body(errors);
	}
	@ExceptionHandler(EmailAlreadyExistsException.class)
	  public ResponseEntity<Map<String,String>> emailExceptionHandler(EmailAlreadyExistsException ex){
		  Map<String,String> errors = new HashMap<>();
// to get the actual message
	        log.warn("Email address already exists: {}", ex.getMessage());
		  errors.put("message", "Email address already exists");
	        return ResponseEntity.badRequest().body(errors);
	  }
	@ExceptionHandler(PatientNotFoundException.class)
	  public ResponseEntity<Map<String,String>> updatePatientdetailsExceptionHandler(PatientNotFoundException ex){
		  Map<String,String> errors = new HashMap<>();
//to get the actual message
	        log.warn("Patient does not exists: {}", ex.getMessage());
		  errors.put("message", "Patient does not exists");
	        return ResponseEntity.badRequest().body(errors);
	  }
}
