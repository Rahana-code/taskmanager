package com.example.task.dto;

import java.time.LocalDate;

public class JobResponseDTO {

    private Long id;
    private String companyName;
    private String position;
    private LocalDate applicationDate;
    private String status;

    // NOTE: password NOT included (hidden feature)

    public JobResponseDTO() {}

    public JobResponseDTO(Long id, String companyName, String position,
                          LocalDate applicationDate, String status) {
        this.id = id;
        this.companyName = companyName;
        this.position = position;
        this.applicationDate = applicationDate;
        this.status = status;
    }

    public Long getId() { return id; }
    public String getCompanyName() { return companyName; }
    public String getPosition() { return position; }
    public LocalDate getApplicationDate() { return applicationDate; }
    public String getStatus() { return status; }
}