package com.manasa.dao;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.manasa.dto.StudentDetailsDTO;
import com.manasa.entity.Student;
import com.manasa.enums.StudentStatus;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long>{

Optional<Student> findByIdAndStatus(Long id, StudentStatus active);

List<Student> findByStatus(StudentStatus active);

boolean existsByEmailAndIdNot(String email, Long id);

}
