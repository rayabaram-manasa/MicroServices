package com.manasa.exception;

public class CourseNotFoundException extends RuntimeException {
	
	public CourseNotFoundException(Long id ) {
		
		super("Course is not Found With ID :" + id );
		
	}

}
