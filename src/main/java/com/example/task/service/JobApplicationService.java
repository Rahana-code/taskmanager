package com.example.task.service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.task.dto.*;
import com.example.task.entity.JobApplication;
import com.example.task.exception.JobValidationException;
import com.example.task.repository.JobApplicationRepository;
import com.example.task.validation.JobValidation;

@Service
public class JobApplicationService {

    private final JobApplicationRepository repo;

    public JobApplicationService(
            JobApplicationRepository repo) {
        this.repo = repo;
    }

    private JobResponseDTO map(JobApplication job) {

        return new JobResponseDTO(
                job.getId(),
                job.getCompanyName(),
                job.getPosition(),
                job.getApplicationDate(),
                job.getStatus());
    }

    public JobResponseDTO create(JobRequestDTO dto) {

        JobValidation.validate(dto);

        JobApplication job = JobApplication.builder()
                .companyName(dto.getCompanyName())
                .position(dto.getPosition())
                .status(dto.getStatus())
                .password(dto.getPassword())
                .applicationDate(LocalDate.now())
                .build();

        return map(repo.save(job));
    }

    public List<JobResponseDTO> getAll() {

        return repo.findAll()
                .stream()
                .map(this::map)
                .collect(Collectors.toList());
    }

    public JobResponseDTO getById(Long id) {

        JobApplication job = repo.findById(id)
                .orElseThrow(() ->
                        new JobValidationException(
                                "Job not found"));

        return map(job);
    }

    public JobResponseDTO update(
            Long id,
            JobRequestDTO dto) {

        JobValidation.validate(dto);

        JobApplication job = repo.findById(id)
                .orElseThrow(() ->
                        new JobValidationException(
                                "Job not found"));

        job.setCompanyName(dto.getCompanyName());
        job.setPosition(dto.getPosition());
        job.setStatus(dto.getStatus());
        job.setPassword(dto.getPassword());

        return map(repo.save(job));
    }

    public void delete(Long id) {

        JobApplication job = repo.findById(id)
                .orElseThrow(() ->
                        new JobValidationException(
                                "Job not found"));

        repo.delete(job);
    }
}