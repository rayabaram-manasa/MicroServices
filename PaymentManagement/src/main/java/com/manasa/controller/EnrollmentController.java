package com.manasa.controller;

import java.util.List;

import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.manasa.dto.EnrollmentDetailsDTO;
import com.manasa.dto.EnrollmentRequestDTO;
import com.manasa.service.EnrollmentService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/enrollments")
@RequiredArgsConstructor
public class EnrollmentController {

	private final EnrollmentService enrollmentService;

	
	@PostMapping
	public ResponseEntity<EnrollmentDetailsDTO> addEnrollment(@RequestBody EnrollmentRequestDTO enrollmentRequestDTO){
		EnrollmentDetailsDTO enrollmentDetailsDTO = enrollmentService.addEnrollment(enrollmentRequestDTO);
	return new ResponseEntity<EnrollmentDetailsDTO>(enrollmentDetailsDTO , HttpStatus.CREATED);
	}
	
	
	@GetMapping("/{id}")
	public ResponseEntity<EnrollmentDetailsDTO> getEnrollmentById(@PathVariable Long id){
		
		EnrollmentDetailsDTO  enrollmentDetailsDTO = enrollmentService.getEnrollmentById(id);
		return new ResponseEntity<EnrollmentDetailsDTO>(enrollmentDetailsDTO,HttpStatus.OK);
	}
	
	@GetMapping
	public ResponseEntity<List<EnrollmentDetailsDTO>>getAllEnrollments(@RequestParam(required = false)Long studentId){
		
		List<EnrollmentDetailsDTO> enrollments = enrollmentService.getAllEnrollments(studentId);
		return new ResponseEntity<List<EnrollmentDetailsDTO>>(enrollments, HttpStatus.OK);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> cancelEnrollment(@PathVariable Long id){
		enrollmentService.cancelEnrollment(id);
		return new ResponseEntity<Void>(HttpStatus.NO_CONTENT);
	}
	
	
}
