package com.manasa.builder;

import com.manasa.dto.BatchDetailsDTO;
import com.manasa.dto.BatchRequestDTO;
import com.manasa.entity.Batch;
import com.manasa.entity.Course;

public class BatchBuilder {

	public static Batch buildBatchFromBatchRequestDTO(BatchRequestDTO batchRequestDTO, Course course) {

		return Batch.builder()
			.batchName(batchRequestDTO.batchName())
			.startDate(batchRequestDTO.startDate())
			.endDate(batchRequestDTO.endDate())
			.course(course)
			.build();

	}

	public static BatchDetailsDTO buildBatchDetailsDTOFromBatch(Batch batch) {

		return BatchDetailsDTO.builder()
			.id(batch.getId())
			.batchName(batch.getBatchName())
			.startDate(batch.getStartDate())
			.endDate(batch.getEndDate())
			.status(batch.getStatus())
			.courseId(batch.getCourse().getId())
			.courseTitle(batch.getCourse().getTitle())
			.build();

	}

	public static void updateBatchFromBatchRequestDTO(Batch batch, BatchRequestDTO batchRequestDTO, Course course) {

		batch.setBatchName(batchRequestDTO.batchName());
		batch.setStartDate(batchRequestDTO.startDate());
		batch.setEndDate(batchRequestDTO.endDate());
		batch.setCourse(course);

	}

	

}
