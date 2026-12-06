package com.manasa.service;

import java.util.List;

import com.manasa.dto.CourseDetailsDTO;
import com.manasa.dto.CourseRequestDTO;

public interface CourseService  {

	public CourseDetailsDTO addCourse(CourseRequestDTO courseRequestDTO);

	public CourseDetailsDTO getCourseById(Long id);

	public List<CourseDetailsDTO> getAllCourses();

	public CourseDetailsDTO updateCourse(Long id, CourseRequestDTO courseRequestDTO);

	public void deleteCourse(Long id);
}
