package com.manasa.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.client.RestClient;

import com.manasa.dto.BatchDetailsDTO;

import com.manasa.exception.InvalidBatchException;


@FeignClient(name ="CourseManagement")
public interface CourseClient{
	
	
	@GetMapping("/batches/{id}")
	public ResponseEntity<BatchDetailsDTO> getBatchById(@PathVariable Long id);
	
}





//The below is using rest Client 
//@Component
//public class CourseClient {
//
//private final RestClient restClient;
//	
//	public CourseClient(RestClient.Builder builder) {
//		this.restClient = builder.baseUrl("http://localhost:8082").build();
//	}
//	
//	public ResponseEntity<BatchDetailsDTO> getBatchById(Long batchId){
//	
//		
//		return restClient.get()
//		         .uri("/batches/{id}" ,batchId)
//		         .retrieve()
//		         .onStatus(status->status.isSameCodeAs(HttpStatus.NOT_FOUND),(req,resp) ->{
//		        	   throw new InvalidBatchException("Batch Not Found With id :" +batchId);
//		           } ) 
//		           .toEntity(BatchDetailsDTO.class);
//		
//	}
//}


