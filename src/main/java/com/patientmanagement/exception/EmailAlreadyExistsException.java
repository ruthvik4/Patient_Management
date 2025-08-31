package com.patientmanagement.exception;

public class EmailAlreadyExistsException extends RuntimeException{

//constructor
	public EmailAlreadyExistsException(String message) {
        super(message);
    }
}
