package com.manasa.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.manasa.dto.ErrorResponseDTO;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(StudentNotFoundException.class)
	public ResponseEntity<ErrorResponseDTO> handleStudentNotFound(StudentNotFoundException ex) {
		return buildErrorResponse(HttpStatus.NOT_FOUND, ex.getMessage());
	}

	@ExceptionHandler(EmailAlreadyExistsException.class)
	public ResponseEntity<ErrorResponseDTO> handleEmailAlreadyExists(EmailAlreadyExistsException ex) {
		return buildErrorResponse(HttpStatus.CONFLICT, ex.getMessage());
	}

	private ResponseEntity<ErrorResponseDTO> buildErrorResponse(HttpStatus status, String message) {
		ErrorResponseDTO errorResponseDTO = new ErrorResponseDTO(status.value(), message, LocalDateTime.now());
		return new ResponseEntity<ErrorResponseDTO>(errorResponseDTO, status);
	}

}