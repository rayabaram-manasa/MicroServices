package com.manasa.dto;

import java.time.LocalDateTime;

import com.manasa.enums.StudentStatus;

import lombok.Builder;

@Builder
public record StudentDetailsDTO(
		
		Long id,
		
		String studentCode,

		String firstName, 
		
		String lastName,

		String email,

		String phone,

		StudentStatus status

		) {


	
}
