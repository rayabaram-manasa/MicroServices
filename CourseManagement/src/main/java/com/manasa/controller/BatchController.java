package com.manasa.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.manasa.dto.BatchDetailsDTO;
import com.manasa.dto.BatchRequestDTO;
import com.manasa.enums.BatchStatus;
import com.manasa.service.BatchService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/batches")
@RequiredArgsConstructor
public class BatchController {
	
	private final BatchService batchService;
	
	@PostMapping
	public ResponseEntity<BatchDetailsDTO> addBatch(@RequestBody BatchRequestDTO batchRequestDTO){
		
		BatchDetailsDTO batchDetailsDTO = batchService.addBatch(batchRequestDTO);
		return new  ResponseEntity<BatchDetailsDTO>(batchDetailsDTO,HttpStatus.CREATED);


	}
	
	@GetMapping("/{id}")
	public ResponseEntity<BatchDetailsDTO> gerBatchById(@PathVariable Long id ){
		
		BatchDetailsDTO batchDetailsDTO = batchService.getBatchById(id);
		return new ResponseEntity<BatchDetailsDTO>(batchDetailsDTO,HttpStatus.OK);
		
	}
	
	@GetMapping
	public ResponseEntity<List<BatchDetailsDTO>> getAllBatches(@RequestParam(required=false)Long courseId){
		List<BatchDetailsDTO>batches =batchService.getAllBatches(courseId);
		return new ResponseEntity<List<BatchDetailsDTO>>(batches, HttpStatus.OK);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<BatchDetailsDTO>updateBatch(@PathVariable Long id, @RequestBody BatchRequestDTO batchRequestDTO){
		BatchDetailsDTO batchDetailsDTO = batchService.updateBatchs(id,batchRequestDTO);
		return new ResponseEntity<BatchDetailsDTO>(batchDetailsDTO,HttpStatus.OK);
		
	}
	
	@PatchMapping("/{id}/status")
	public ResponseEntity<BatchDetailsDTO> updateBatchStatus(@PathVariable Long id, @RequestParam BatchStatus status) {

		BatchDetailsDTO batchDetailsDTO = batchService.updateBatchStatus(id, status);
		return new ResponseEntity<BatchDetailsDTO>(batchDetailsDTO, HttpStatus.OK);

	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteBatch(@PathVariable Long id) {

		batchService.deleteBatch(id);
		return new ResponseEntity<Void>(HttpStatus.NO_CONTENT);

	}
	

}
