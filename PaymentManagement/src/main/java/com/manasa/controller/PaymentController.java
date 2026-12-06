package com.manasa.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.manasa.dto.PaymentDetailsDTO;
import com.manasa.dto.PaymentRequestDTO;
import com.manasa.service.PaymentService;

import lombok.RequiredArgsConstructor;
@RestController
@RequestMapping("/payments")
@RequiredArgsConstructor
public class PaymentController {
private final PaymentService paymentService;
	
	@PostMapping
	public ResponseEntity<PaymentDetailsDTO> makePayment(@RequestBody PaymentRequestDTO paymentRequestDTO){
	PaymentDetailsDTO paymentDetailsDTO = paymentService.makePayment(paymentRequestDTO);
	return new ResponseEntity<PaymentDetailsDTO>(paymentDetailsDTO , HttpStatus.CREATED);
	
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<PaymentDetailsDTO> getPaymentById(@PathVariable Long id) {

		PaymentDetailsDTO paymentDetailsDTO = paymentService.getPaymentById(id);
		return new ResponseEntity<PaymentDetailsDTO>(paymentDetailsDTO, HttpStatus.OK);

	}

	@GetMapping
	public ResponseEntity<List<PaymentDetailsDTO>> getAllPayments(@RequestParam(required = false) Long enrollmentId) {

		List<PaymentDetailsDTO> payments = paymentService.getAllPayments(enrollmentId);
		return new ResponseEntity<List<PaymentDetailsDTO>>(payments, HttpStatus.OK);

	}
	
}
