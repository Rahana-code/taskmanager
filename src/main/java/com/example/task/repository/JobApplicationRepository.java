package com.example.task.repository;

import java.util.List;

import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

import com.example.task.entity.JobApplication;

public interface JobApplicationRepository extends JpaRepository<JobApplication, Long> {

    // CUSTOM QUERY FEATURE
    @Query("SELECT j FROM JobApplication j WHERE j.status = :status")
    List<JobApplication> findByStatus(@Param("status") String status);
}