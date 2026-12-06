package com.manasa.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.manasa.dto.CourseDetailsDTO;
import com.manasa.dto.CourseRequestDTO;
import com.manasa.service.CourseService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/courses")
@RequiredArgsConstructor
public class CourseController {
	
	private final CourseService courseService;
	
@PostMapping
	public ResponseEntity<CourseDetailsDTO> addCourse(@RequestBody CourseRequestDTO courseRequestDTO){
	CourseDetailsDTO courseDetailsDTO = courseService.addCourse(courseRequestDTO);
	
	
	return new ResponseEntity<CourseDetailsDTO>(courseDetailsDTO,HttpStatus.CREATED) ;
	}

@GetMapping("/{id}")
public ResponseEntity<CourseDetailsDTO>getCourseById(@PathVariable Long id){
	
	CourseDetailsDTO courseDetailsDTO = courseService.getCourseById(id);
	return new ResponseEntity<CourseDetailsDTO>(courseDetailsDTO ,HttpStatus.OK);
}

@GetMapping
public ResponseEntity<List<CourseDetailsDTO>> getAllCourses(){
	
	List<CourseDetailsDTO> courses = courseService.getAllCourses();
	 return new ResponseEntity<List<CourseDetailsDTO>>(courses,HttpStatus.OK);
}

@PutMapping("/{id}")
public ResponseEntity<CourseDetailsDTO> updateCourse(@PathVariable Long id, @RequestBody CourseRequestDTO courseRequestDTO ){
	
	CourseDetailsDTO courseDetailsDTO = courseService.updateCourse(id, courseRequestDTO);
	return new ResponseEntity<CourseDetailsDTO>(courseDetailsDTO,HttpStatus.OK);
}

@DeleteMapping("/{id}")
public ResponseEntity<Void> deleteCourse(@PathVariable Long id){
	
	courseService.deleteCourse(id);
	return new ResponseEntity<Void>(HttpStatus.NO_CONTENT);
}
	

}
