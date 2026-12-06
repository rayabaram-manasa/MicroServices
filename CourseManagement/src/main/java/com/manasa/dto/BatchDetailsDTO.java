package com.manasa.dto;

import java.time.LocalDate;

import com.manasa.enums.BatchStatus;

import lombok.Builder;

@Builder
public record BatchDetailsDTO(Long id,

		String batchName,

		LocalDate startDate,

		LocalDate endDate,

		BatchStatus status,

		Long courseId,

		String courseTitle

) {

}
