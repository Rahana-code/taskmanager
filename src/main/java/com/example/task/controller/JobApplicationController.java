package com.example.task.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.task.dto.*;
import com.example.task.service.JobApplicationService;

@RestController
@RequestMapping("/applications")
public class JobApplicationController {

    private final JobApplicationService service;

    public JobApplicationController(JobApplicationService service) {
        this.service = service;
    }

    @PostMapping
    public JobResponseDTO create(@RequestBody JobRequestDTO dto) {
        return service.create(dto);
    }

    @GetMapping
    public List<JobResponseDTO> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public JobResponseDTO getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public JobResponseDTO update(@PathVariable Long id,
                                 @RequestBody JobRequestDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Deleted successfully";
    }

    @GetMapping("/status/{status}")
    public List<JobResponseDTO> getByStatus(@PathVariable String status) {
        return service.getByStatus(status);
    }
}