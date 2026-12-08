package com.manasa.client;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import com.manasa.dto.StudentDetailsDTO;
import com.manasa.exception.InvalidStudentException;


@Component
public class StudentClient {

	
	private final RestClient restClient;
	
	public StudentClient(RestClient.Builder builder) {
		this.restClient = builder.baseUrl("http://STUDENTMANAGEMENT").build();
	}
	
	public ResponseEntity<StudentDetailsDTO> getStudentById(Long studentId){
	
	return	restClient.get()
		           .uri("/students/{id}",studentId)
		           .retrieve()
		           .onStatus(status->status.isSameCodeAs(HttpStatus.NOT_FOUND),(req,resp) ->{
		        	   throw new InvalidStudentException("Student Not Found With id :" +studentId);
		           } ) 
		           .toEntity(StudentDetailsDTO.class);
//	               .body() for plain Data.... not for DTO's
		
	}
}
