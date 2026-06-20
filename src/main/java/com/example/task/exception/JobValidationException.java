package com.example.task.exception;

public class JobValidationException extends RuntimeException {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public JobValidationException(String message) {
        super(message);
    }
}