package com.manasa.service.Impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.manasa.builder.BatchBuilder;
import com.manasa.dao.BatchRepository;
import com.manasa.dao.CourseRepository;
import com.manasa.dto.BatchDetailsDTO;
import com.manasa.dto.BatchRequestDTO;
import com.manasa.entity.Batch;
import com.manasa.entity.Course;
import com.manasa.enums.BatchStatus;
import com.manasa.enums.CourseStatus;
import com.manasa.exception.BatchNameAlreadyExistsException;
import com.manasa.exception.BatchNotFoundException;
import com.manasa.exception.CourseNotFoundException;
import com.manasa.exception.InvalidBatchRequestException;
import com.manasa.service.BatchService;

import lombok.RequiredArgsConstructor;



@Service
@RequiredArgsConstructor
public class BatchServiceImpl implements BatchService{
	
	private final BatchRepository batchRepository;
	
	private final CourseRepository courseRepository;
	
	
	@Override
	@Transactional
	public BatchDetailsDTO addBatch(BatchRequestDTO batchRequestDTO) {

		if (batchRepository.existsByBatchName(batchRequestDTO.batchName())) {
			throw new BatchNameAlreadyExistsException(batchRequestDTO.batchName());
		}

		validateBatchDates(batchRequestDTO);

		Course course = findActiveCourse(batchRequestDTO.courseId());

		Batch batch = BatchBuilder.buildBatchFromBatchRequestDTO(batchRequestDTO, course);

		Batch savedBatch = batchRepository.save(batch);

		return BatchBuilder.buildBatchDetailsDTOFromBatch(savedBatch);

	}
	
	
	
	private Course findActiveCourse(Long courseId) {

		return courseRepository.findByIdAndStatus(courseId, CourseStatus.ACTIVE)
				.orElseThrow(() -> new CourseNotFoundException(courseId));

	}

	private void validateBatchDates(BatchRequestDTO batchRequestDTO) {

		if (batchRequestDTO.endDate() != null && batchRequestDTO.endDate().isBefore(batchRequestDTO.startDate())) {
			throw new InvalidBatchRequestException("End date cannot be before start date");
		}}



	@Override
	@Transactional(readOnly = true)
	public BatchDetailsDTO getBatchById(Long id) {
		Batch batch = findBatch(id);
		return BatchBuilder.buildBatchDetailsDTOFromBatch(batch);
	}



	private Batch findBatch(Long id) {
		
		return batchRepository.findByIdAndStatusNot(id, BatchStatus.CANCELLED)
				.orElseThrow(() -> new BatchNotFoundException(id));

	}



	@Override
	@Transactional(readOnly = true)
	public List<BatchDetailsDTO> getAllBatches(Long courseId) {
		
		List<Batch> batches = (courseId == null)
				? batchRepository.findByStatusNot(BatchStatus.CANCELLED)
			    :batchRepository.findByCourseIdAndStatusNot(courseId, BatchStatus.CANCELLED);
		
				
		return  batches.stream()
				.map(BatchBuilder::buildBatchDetailsDTOFromBatch)
				.toList();
		
		
	}



	@Override
	@Transactional
	public BatchDetailsDTO updateBatchs(Long id, BatchRequestDTO batchRequestDTO) {

		Batch batch = findBatch(id);
		
		if (batchRepository.existsByBatchNameAndIdNot(batchRequestDTO.batchName(), id)) {
			throw new BatchNameAlreadyExistsException(batchRequestDTO.batchName());
			
		}
		
		
		validateBatchDates(batchRequestDTO);

		Course course = findActiveCourse(batchRequestDTO.courseId());

		 BatchBuilder.updateBatchFromBatchRequestDTO(batch,batchRequestDTO, course);

		Batch updateBatch = batchRepository.save(batch);
		return  BatchBuilder.buildBatchDetailsDTOFromBatch(updateBatch);
	}



	@Override
	@Transactional
	public BatchDetailsDTO updateBatchStatus(Long id, BatchStatus status) {
		if (status == BatchStatus.CANCELLED) {
			
			throw new InvalidBatchRequestException("Use delete API to cancel a batch");
		}
		
		Batch batch = findBatch(id);
		 
		batch.setStatus(status);
		
		Batch updateBatch = batchRepository.save(batch);
		return BatchBuilder.buildBatchDetailsDTOFromBatch(updateBatch);
	}



	@Override
	@Transactional
	public void deleteBatch(Long id) {
		
		Batch batch = findBatch(id);
		
		batch.setStatus(BatchStatus.CANCELLED);
		
		batchRepository.save(batch);
		
	}
	
	

}
