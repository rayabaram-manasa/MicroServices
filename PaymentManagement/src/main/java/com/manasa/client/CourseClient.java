package com.manasa.client;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import com.manasa.dto.BatchDetailsDTO;

import com.manasa.exception.InvalidBatchException;

@Component
public class CourseClient {

private final RestClient restClient;
	
	public CourseClient(RestClient.Builder builder) {
		this.restClient = builder.baseUrl("http://localhost:8082").build();
	}
	
	public ResponseEntity<BatchDetailsDTO> getBatchById(Long batchId){
	
		
		return restClient.get()
		         .uri("/batches/{id}" ,batchId)
		         .retrieve()
		         .onStatus(status->status.isSameCodeAs(HttpStatus.NOT_FOUND),(req,resp) ->{
		        	   throw new InvalidBatchException("Batch Not Found With id :" +batchId);
		           } ) 
		           .toEntity(BatchDetailsDTO.class);
		
	}
}


