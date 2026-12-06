package com.manasa.dto;

import com.manasa.enums.PaymentStatus;

import lombok.Builder;

@Builder
public record PaymentDetailsDTO(Long id,

		Long enrollmentId,

		Double amount,

		PaymentStatus status,

		String transactionId

) {

}
