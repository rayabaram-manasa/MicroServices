package com.manasa.exception;

public class EmailAlreadyExistsException extends RuntimeException {

	public EmailAlreadyExistsException(String email) {
		super("Student already exists with email : " + email);
	}
	
}
