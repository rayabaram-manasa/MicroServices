package com.manasa.service;


import java.util.List;

import com.manasa.dto.PaymentDetailsDTO;
import com.manasa.dto.PaymentRequestDTO;

public interface PaymentService {

	public PaymentDetailsDTO makePayment(PaymentRequestDTO paymentRequestDTO);

	public PaymentDetailsDTO getPaymentById(Long id);

	public List<PaymentDetailsDTO> getAllPayments(Long enrollmentId);

}
