package com.manasa.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.manasa.dto.StudentRequestDTO;
import com.manasa.entity.Student;
import com.manasa.service.StudentService;

import lombok.RequiredArgsConstructor;

import com.manasa.dao.StudentRepository;
import com.manasa.dto.StudentDetailsDTO;

@RestController
@RequestMapping("/students")
@RequiredArgsConstructor
public class StudentController {

	private final StudentService studentService;
	
	private final StudentRepository studentRepository;
	
	@PostMapping
	public ResponseEntity<StudentDetailsDTO> addStudent(@RequestBody StudentRequestDTO studentRequestDTO) {
		
		
	StudentDetailsDTO studentDetailsDTO =	studentService.addStudent(studentRequestDTO);
	
	return new ResponseEntity<StudentDetailsDTO>(studentDetailsDTO, HttpStatus.CREATED);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<StudentDetailsDTO>getStudentById(@PathVariable Long id){
		
		StudentDetailsDTO studentDetailsDTO = studentService.getStudentById(id);
		return new ResponseEntity<StudentDetailsDTO>(studentDetailsDTO, HttpStatus.OK);
		
	}
	
	@GetMapping
	public ResponseEntity<List<StudentDetailsDTO>>getAllStudents(){
		 List<StudentDetailsDTO>students = studentService.getAllStudents();
		 return new ResponseEntity<List<StudentDetailsDTO>>(students,HttpStatus.OK);
	}
	
	
	
	
	
	@PutMapping("/{id}")
	public ResponseEntity<StudentDetailsDTO> updateStudent(@PathVariable Long id,@RequestBody StudentRequestDTO studentRequestDTO){
		StudentDetailsDTO studentDetailsDTO = studentService.updateStudent(id, studentRequestDTO);
		return new ResponseEntity<StudentDetailsDTO>(studentDetailsDTO, HttpStatus.OK);
		
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteStudent(@PathVariable Long id){
		
		studentService.deleteStudent(id);
		return new ResponseEntity<Void>(HttpStatus.NO_CONTENT);
	}
	
	
	@GetMapping("/page")
	public Page<Student>getStudentsByPage(@RequestParam int page ,@RequestParam int limit){
		
		Pageable pageRequest = PageRequest.of(page, limit);
		
		Page<Student> pageData = studentRepository.findAll(pageRequest);
		return pageData;
	}
	
}
