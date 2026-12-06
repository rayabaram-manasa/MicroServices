package com.manasa.service.Impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.manasa.builder.StudentBuilder;
import com.manasa.dao.StudentRepository;
import com.manasa.dto.StudentDetailsDTO;
import com.manasa.dto.StudentRequestDTO;
import com.manasa.entity.Student;
import com.manasa.enums.StudentStatus;
import com.manasa.exception.EmailAlreadyExistsException;
import com.manasa.exception.StudentNotFoundException;
import com.manasa.service.StudentService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

	private final StudentRepository studentRepository;

	@Override
	public StudentDetailsDTO addStudent(StudentRequestDTO studentRequestDTO) {

		Student student = StudentBuilder.buildStudentFromStudentRequestDTO(studentRequestDTO);
		
		Student savedStudent = studentRepository.save(student);

		return StudentBuilder.buildStudentDetailsDTOFromStudent(savedStudent);

	}

	@Override
	public StudentDetailsDTO getStudentById(Long id) {
		
		Student student = findActiveStudent(id);
		
		return StudentBuilder.buildStudentDetailsDTOFromStudent(student);
		
	
	}
	
	
	@Override
	public List<StudentDetailsDTO> getAllStudents() {
		
		return studentRepository.findByStatus(StudentStatus.ACTIVE)
				.stream()
				.map(StudentBuilder::buildStudentDetailsDTOFromStudent)
				.toList();
	}


	@Override
	@Transactional
	public StudentDetailsDTO updateStudent(Long id, StudentRequestDTO studentRequestDTO) {
		
		Student student = findActiveStudent(id);
		
		if(studentRepository.existsByEmailAndIdNot(studentRequestDTO.email(),id)) {
			throw new EmailAlreadyExistsException(studentRequestDTO.email());
			
		}
		
		StudentBuilder.updateStudentFromStudentRequestDTO(student,studentRequestDTO);
		
		Student updateStudent = studentRepository.save(student);
		return StudentBuilder.buildStudentDetailsDTOFromStudent(updateStudent);
		
		
		
	}
	
	
	@Override
	@Transactional
	public void deleteStudent(Long id) {
		Student student = findActiveStudent(id);
		
		student.setStatus(StudentStatus.INACTIVE);
		studentRepository.save(student);
		
	}

	

	private Student findActiveStudent(Long id) {

		return studentRepository.findByIdAndStatus(id, StudentStatus.ACTIVE)
				.orElseThrow(() -> new StudentNotFoundException(id));

	}

	

	
}
