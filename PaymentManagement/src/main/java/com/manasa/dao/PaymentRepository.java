package com.manasa.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.manasa.entity.Payment;

@Repository
public interface PaymentRepository extends JpaRepository <Payment, Long>{

	List<Payment> findByEnrollmentId(Long enrollmentId);

}
