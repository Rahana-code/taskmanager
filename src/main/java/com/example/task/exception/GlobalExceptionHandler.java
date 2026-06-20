package com.example.task.exception;

import java.time.LocalDateTime;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.example.task.dto.ErrorResponseDTO;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(JobValidationException.class)
    public ResponseEntity<ErrorResponseDTO> handleValidation(JobValidationException ex) {

        return new ResponseEntity<>(
                new ErrorResponseDTO(
                        LocalDateTime.now(),
                        400,
                        ex.getMessage()
                ),
                HttpStatus.BAD_REQUEST
        );
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponseDTO> handleGeneric(Exception ex) {

        return new ResponseEntity<>(
                new ErrorResponseDTO(
                        LocalDateTime.now(),
                        500,
                        ex.getMessage()
                ),
                HttpStatus.INTERNAL_SERVER_ERROR
        );
    }
}