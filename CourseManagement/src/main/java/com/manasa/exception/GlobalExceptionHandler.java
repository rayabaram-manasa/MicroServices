package com.manasa.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.manasa.dto.ErrorResponseDTO;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler({CourseNotFoundException.class, BatchNotFoundException.class })
	public ResponseEntity<ErrorResponseDTO> handleNotFound(RuntimeException ex) {
		return buildErrorResponse(HttpStatus.NOT_FOUND, ex.getMessage());
	}

	@ExceptionHandler(BatchNameAlreadyExistsException.class)
	public ResponseEntity<ErrorResponseDTO> handleBatchNameAlreadyExists(BatchNameAlreadyExistsException ex) {
		return buildErrorResponse(HttpStatus.CONFLICT, ex.getMessage());
	}

	@ExceptionHandler(InvalidBatchRequestException.class)
	public ResponseEntity<ErrorResponseDTO> handleInvalidBatchRequest(InvalidBatchRequestException ex) {
		return buildErrorResponse(HttpStatus.BAD_REQUEST, ex.getMessage());
	}

	private ResponseEntity<ErrorResponseDTO> buildErrorResponse(HttpStatus status, String message) {
		ErrorResponseDTO errorResponseDTO = new ErrorResponseDTO(status.value(), message, LocalDateTime.now());
		return new ResponseEntity<ErrorResponseDTO>(errorResponseDTO, status);
	}

}