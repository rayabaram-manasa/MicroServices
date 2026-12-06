package com.manasa.builder;

import com.manasa.dto.CourseDetailsDTO;
import com.manasa.dto.CourseRequestDTO;
import com.manasa.entity.Course;



public class CourseBuilder {

	public static Course buildCourseFromCourseRequestDTO(CourseRequestDTO courseRequestDTO) {

		return Course.builder()
			.title(courseRequestDTO.title())
			.description(courseRequestDTO.description())
			.price(courseRequestDTO.price())
			.build();

	}

	public static CourseDetailsDTO buildCourseDetailsDTOFromCourse(Course course) {

		return CourseDetailsDTO.builder()
			.id(course.getId())
			.title(course.getTitle())
			.description(course.getDescription())
			.price(course.getPrice())
			.status(course.getStatus())
			.build();

	}

	public static void updateCourseFromCourseRequestDTO(Course course, CourseRequestDTO courseRequestDTO) {

		course.setTitle(courseRequestDTO.title());
		course.setDescription(courseRequestDTO.description());
		course.setPrice(courseRequestDTO.price());

	}

	

}
