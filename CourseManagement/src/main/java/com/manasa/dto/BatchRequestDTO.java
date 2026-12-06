package com.manasa.dto;

import java.time.LocalDate;

public record BatchRequestDTO(String batchName, LocalDate startDate, LocalDate endDate, Long courseId) {
}
