package com.example.task.entity;

import java.time.LocalDate;

import jakarta.persistence.*;

@Entity
public class JobApplication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String companyName;
    private String position;
    private LocalDate applicationDate;
    private String status;

    // "hide password feature" (stored but never returned)
    private String password;

    public JobApplication() {}

    public Long getId() { return id; }

    public void setId(Long id) { this.id = id; }

    public String getCompanyName() { return companyName; }

    public void setCompanyName(String companyName) { this.companyName = companyName; }

    public String getPosition() { return position; }

    public void setPosition(String position) { this.position = position; }

    public LocalDate getApplicationDate() { return applicationDate; }

    public void setApplicationDate(LocalDate applicationDate) { this.applicationDate = applicationDate; }

    public String getStatus() { return status; }

    public void setStatus(String status) { this.status = status; }

    public String getPassword() { return password; }

    public void setPassword(String password) { this.password = password; }
}