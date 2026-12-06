package com.manasa.dto;

import com.manasa.enums.EnrollmentStatus;

import lombok.Builder;

@Builder
public record EnrollmentDetailsDTO(Long id,

		Long studentId,

		Long batchId,

		Double amount,

		EnrollmentStatus status

) {

}