package com.manasa.exception;

public class EnrollmentAlreadyExistsException extends RuntimeException {

	public EnrollmentAlreadyExistsException(Long studentId, Long batchId) {
		super("Student " + studentId + " is already enrolled in batch " + batchId);
	}
}
