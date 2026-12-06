package com.manasa.service.Impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.manasa.builder.CourseBuilder;
import com.manasa.dao.CourseRepository;
import com.manasa.dto.CourseDetailsDTO;
import com.manasa.dto.CourseRequestDTO;
import com.manasa.entity.Course;
import com.manasa.enums.CourseStatus;
import com.manasa.exception.CourseNotFoundException;
import com.manasa.service.CourseService;

import lombok.RequiredArgsConstructor;
@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {

	private final CourseRepository courseRepository;

	@Override
	public CourseDetailsDTO addCourse(CourseRequestDTO courseRequestDTO) {

		Course course = CourseBuilder.buildCourseFromCourseRequestDTO(courseRequestDTO);

		Course savedCourse = courseRepository.save(course);

		return CourseBuilder.buildCourseDetailsDTOFromCourse(savedCourse);

	}

	@Override
	public CourseDetailsDTO getCourseById(Long id) {

		Course course = findActiveCourse(id);

		return CourseBuilder.buildCourseDetailsDTOFromCourse(course);

	}

	@Override
	public List<CourseDetailsDTO> getAllCourses() {

		return courseRepository.findByStatus(CourseStatus.ACTIVE)
				.stream()
				.map(CourseBuilder::buildCourseDetailsDTOFromCourse)
				.toList();

	}

	@Override
	@Transactional
	public CourseDetailsDTO updateCourse(Long id, CourseRequestDTO courseRequestDTO) {

		Course course = findActiveCourse(id);

		CourseBuilder.updateCourseFromCourseRequestDTO(course, courseRequestDTO);

		Course updatedCourse = courseRepository.save(course);

		return CourseBuilder.buildCourseDetailsDTOFromCourse(updatedCourse);

	}

	@Override
	@Transactional
	public void deleteCourse(Long id) {

		Course course = findActiveCourse(id);

		course.setStatus(CourseStatus.INACTIVE);

		courseRepository.save(course);

	}

	private Course findActiveCourse(Long id) {

		return courseRepository.findByIdAndStatus(id, CourseStatus.ACTIVE)
				.orElseThrow(() -> new CourseNotFoundException(id));

	}

}