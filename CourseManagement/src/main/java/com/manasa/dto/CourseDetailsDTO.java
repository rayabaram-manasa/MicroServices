package com.manasa.dto;

import com.manasa.enums.CourseStatus;

import lombok.Builder;

@Builder
public record CourseDetailsDTO( 
		
		
		Long id,
		
		String title,
		
		String description,
		
		Double price,
		
		CourseStatus status
		) {

}
