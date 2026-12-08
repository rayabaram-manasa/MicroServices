package com.manasa.service;

import java.util.List;

import com.manasa.dto.StudentDetailsDTO;
import com.manasa.dto.StudentRequestDTO;

public interface StudentService {

	public StudentDetailsDTO addStudent(StudentRequestDTO studentRequestDTO);

	public StudentDetailsDTO getStudentById(Long id);

	public List<StudentDetailsDTO> getAllStudents();

	public StudentDetailsDTO updateStudent(Long id, StudentRequestDTO studentRequestDTO);

	public void deleteStudent(Long id);

}
