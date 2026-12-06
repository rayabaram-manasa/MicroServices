package com.manasa.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.manasa.entity.Enrollment;
import com.manasa.enums.EnrollmentStatus;

@Repository
public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {

boolean  existsByStudentIdAndBatchIdAndStatusNot(Long studentId, Long batchId, EnrollmentStatus cancelled);

Optional<Enrollment> findByIdAndStatusNot(Long id, EnrollmentStatus status);

List<Enrollment> findByStatusNot(EnrollmentStatus status);

List<Enrollment> findByStudentIdAndStatusNot(Long studentId, EnrollmentStatus status);

	
}
