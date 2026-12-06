package com.manasa.builder;

import com.manasa.dto.PaymentDetailsDTO;
import com.manasa.entity.Enrollment;
import com.manasa.entity.Payment;
import com.manasa.enums.PaymentStatus;

public class PaymentBuilder {
	public static Payment buildPayment(Enrollment enrollment, PaymentStatus status, String transactionId) {

		return Payment.builder()
			.enrollment(enrollment)
			.status(status)
			.transactionId(transactionId)
			.build();

	}

	public static PaymentDetailsDTO buildPaymentDetailsDTOFromPayment(Payment payment) {

		return PaymentDetailsDTO.builder()
			.id(payment.getId())
			.enrollmentId(payment.getEnrollment().getId())
			.amount(payment.getEnrollment().getAmount())
			.status(payment.getStatus())
			.transactionId(payment.getTransactionId())
			.build();

	}
}
