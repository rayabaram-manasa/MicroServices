package com.manasa.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.manasa.entity.Course;
import com.manasa.enums.CourseStatus;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {

	Optional<Course> findByIdAndStatus(Long id, CourseStatus status);

	List<Course> findByStatus(CourseStatus status);

}