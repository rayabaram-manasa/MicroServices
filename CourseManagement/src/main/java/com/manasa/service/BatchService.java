package com.manasa.service;

import java.util.List;

import com.manasa.dto.BatchDetailsDTO;
import com.manasa.dto.BatchRequestDTO;
import com.manasa.enums.BatchStatus;

public interface BatchService {

	public BatchDetailsDTO addBatch(BatchRequestDTO batchRequestDTO);

	public BatchDetailsDTO getBatchById(Long id);

	public List<BatchDetailsDTO> getAllBatches(Long courseId);

	public BatchDetailsDTO updateBatchs(Long id, BatchRequestDTO batchRequestDTO);

	public BatchDetailsDTO updateBatchStatus(Long id, BatchStatus status);

	public void deleteBatch(Long id);

}
