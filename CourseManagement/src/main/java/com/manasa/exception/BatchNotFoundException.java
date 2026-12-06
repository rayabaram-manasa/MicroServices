package com.manasa.exception;

public class BatchNotFoundException  extends RuntimeException{

	public BatchNotFoundException(Long id) {
		super("The batch you are looking for is not found with id :" + id);
	}
}
