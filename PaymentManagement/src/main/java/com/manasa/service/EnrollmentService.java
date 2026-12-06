package com.manasa.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.manasa.dto.EnrollmentDetailsDTO;
import com.manasa.dto.EnrollmentRequestDTO;


public interface EnrollmentService {

	public EnrollmentDetailsDTO addEnrollment(EnrollmentRequestDTO enrollmentRequestDTO);

	public EnrollmentDetailsDTO getEnrollmentById(Long id);

	public List<EnrollmentDetailsDTO> getAllEnrollments(Long studentId);

	public void cancelEnrollment(Long id);

}
