package com.example.task.validation;

import com.example.task.dto.JobRequestDTO;
import com.example.task.exception.JobValidationException;

public class JobValidation {

    public static void validate(JobRequestDTO dto) {

        if (dto.getCompanyName() == null || dto.getCompanyName().isBlank()) {
            throw new JobValidationException("Company name cannot be empty");
        }

        if (dto.getPosition() == null || dto.getPosition().isBlank()) {
            throw new JobValidationException("Position cannot be empty");
        }

        if (dto.getStatus() == null || dto.getStatus().isBlank()) {
            throw new JobValidationException("Status cannot be empty");
        }

        if (dto.getPassword() == null || dto.getPassword().length() < 4) {
            throw new JobValidationException("Password must be at least 4 characters");
        }
    }
}