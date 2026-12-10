package com.manasa.service.impl;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import com.manasa.builder.EnrollmentBuilder;
import com.manasa.client.CourseClient;
import com.manasa.client.StudentClient;
import com.manasa.dao.EnrollmentRepository;
import com.manasa.dto.BatchDetailsDTO;
import com.manasa.dto.EnrollmentDetailsDTO;
import com.manasa.dto.EnrollmentRequestDTO;
import com.manasa.dto.StudentDetailsDTO;
import com.manasa.entity.Enrollment;
import com.manasa.enums.EnrollmentStatus;
import com.manasa.exception.EnrollmentAlreadyExistsException;
import com.manasa.exception.EnrollmentNotFoundException;
import com.manasa.exception.InvalidEnrollmentStateException;
import com.manasa.exception.InvalidStudentException;
import com.manasa.service.EnrollmentService;


import lombok.RequiredArgsConstructor;
@Service
@RequiredArgsConstructor
public class EnrollmentServiceImpl implements EnrollmentService {

	private final EnrollmentRepository enrollmentRepository;
	
	private final StudentClient studentClient;
	
	private final CourseClient courseClient;
	
	@Override
	public EnrollmentDetailsDTO addEnrollment(EnrollmentRequestDTO enrollmentRequestDTO) {
		
		ResponseEntity<StudentDetailsDTO> studentDetailsDTO = studentClient.getStudentById(enrollmentRequestDTO.studentId());
		
		ResponseEntity<BatchDetailsDTO> batchDetailsDTO = courseClient.getBatchById(enrollmentRequestDTO.batchId());
		
		



		
		//Normal error thow before 		writing the error class in StudentClient.java
		
		//		System.out.println("====================================");
//		System.out.println(studentDetailsDTO);
//		
//		if(studentDetailsDTO == null) {
//			throw new InvalidStudentException("Student Doesnt Exist");
//		}
		
		if (enrollmentRepository.existsByStudentIdAndBatchIdAndStatusNot(enrollmentRequestDTO.studentId(),
				enrollmentRequestDTO.batchId(),EnrollmentStatus.CANCELLED)) {
			throw new EnrollmentAlreadyExistsException(enrollmentRequestDTO.studentId(), enrollmentRequestDTO.batchId());
			
		}
		
		Enrollment enrollment = EnrollmentBuilder.buildEnrollmentFromEnrollmentRequestDTO(enrollmentRequestDTO);
		
		Enrollment saveEnrollment = enrollmentRepository.save(enrollment);
		
		return EnrollmentBuilder.buildEnrollmentDetailsDTOFromEnrollment(saveEnrollment);
	
	}


	@Override
	public EnrollmentDetailsDTO getEnrollmentById(Long id) {
		Enrollment enrollment = findEnrollment(id);
		return EnrollmentBuilder.buildEnrollmentDetailsDTOFromEnrollment(enrollment);
	}


	private Enrollment findEnrollment(Long id) {
		
		return enrollmentRepository.findByIdAndStatusNot(id,EnrollmentStatus.CANCELLED)
				.orElseThrow(() -> new EnrollmentNotFoundException(id));
	}


	@Override
	public List<EnrollmentDetailsDTO> getAllEnrollments(Long studentId) {
		List<Enrollment> enrollments = (studentId == null)
				? enrollmentRepository.findByStatusNot(EnrollmentStatus.CANCELLED)
				: enrollmentRepository.findByStudentIdAndStatusNot(studentId, EnrollmentStatus.CANCELLED);

		return enrollments.stream()
				.map(EnrollmentBuilder::buildEnrollmentDetailsDTOFromEnrollment)
				.toList();
	}


	@Override
	@Transactional
	public void cancelEnrollment(Long id) {

		Enrollment enrollment = findEnrollment(id);

		if (enrollment.getStatus() == EnrollmentStatus.ACTIVE) {
			throw new InvalidEnrollmentStateException("Paid enrollment cannot be cancelled");
		}

		enrollment.setStatus(EnrollmentStatus.CANCELLED);

		enrollmentRepository.save(enrollment);

	}
	
	
	

}
