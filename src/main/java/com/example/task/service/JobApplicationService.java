package com.example.task.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.cache.annotation.CacheConfig;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.example.task.dto.JobRequestDTO;
import com.example.task.dto.JobResponseDTO;
import com.example.task.entity.JobApplication;
import com.example.task.exception.JobValidationException;
import com.example.task.repository.JobApplicationRepository;
import com.example.task.validation.JobValidation;

@Service
@CacheConfig(cacheNames = "jobs")
public class JobApplicationService {

    private final JobApplicationRepository repo;

    public JobApplicationService(JobApplicationRepository repo) {
        this.repo = repo;
    }

    // ---------------- MAPPER ----------------
    public JobResponseDTO map(JobApplication j) {
        return new JobResponseDTO(
                j.getId(),
                j.getCompanyName(),
                j.getPosition(),
                j.getApplicationDate(),
                j.getStatus()
        );
    }

    // ---------------- CREATE ----------------
    @CachePut(key = "#result.id")
    public JobResponseDTO create(JobRequestDTO dto) {

        JobValidation.validate(dto);

        JobApplication j = new JobApplication();
        j.setCompanyName(dto.getCompanyName());
        j.setPosition(dto.getPosition());
        j.setStatus(dto.getStatus());
        j.setPassword(dto.getPassword()); // stored but hidden
        j.setApplicationDate(LocalDate.now());

        JobApplication saved = repo.save(j);

        return map(saved);
    }

    // ❗ FIX: DO NOT CACHE LIST (prevents stale data issue)
    public List<JobResponseDTO> getAll() {
        return repo.findAll()
                .stream()
                .map(this::map)
                .toList();
    }

    // ---------------- GET BY ID ----------------
    @Cacheable(key = "#id")
    public JobResponseDTO getById(Long id) {

        JobApplication j = repo.findById(id)
                .orElseThrow(() ->
                        new JobValidationException("Application not found with id: " + id));

        return map(j);
    }

    // ---------------- UPDATE ----------------
    @CachePut(key = "#id")
    public JobResponseDTO update(Long id, JobRequestDTO dto) {

        JobValidation.validate(dto);

        JobApplication j = repo.findById(id)
                .orElseThrow(() ->
                        new JobValidationException("Application not found with id: " + id));

        j.setCompanyName(dto.getCompanyName());
        j.setPosition(dto.getPosition());
        j.setStatus(dto.getStatus());
        j.setPassword(dto.getPassword());

        JobApplication updated = repo.save(j);

        return map(updated);
    }

    // ---------------- DELETE ----------------
    @CacheEvict(key = "#id")
    public void delete(Long id) {

        if (!repo.existsById(id)) {
            throw new JobValidationException("Application not found with id: " + id);
        }

        repo.deleteById(id);
    }

    // ---------------- CUSTOM QUERY ----------------
    public List<JobResponseDTO> getByStatus(String status) {
        return repo.findByStatus(status)
                .stream()
                .map(this::map)
                .toList();
    }
}