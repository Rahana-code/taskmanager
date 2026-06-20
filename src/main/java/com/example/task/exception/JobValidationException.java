package com.example.task.exception;

public class JobValidationException extends RuntimeException {

    public JobValidationException(String message) {
        super(message);
    }
}