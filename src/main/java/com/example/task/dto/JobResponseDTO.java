package com.example.task.dto;

import java.time.LocalDate;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class JobResponseDTO {

    private Long id;
    private String companyName;
    private String position;
    private LocalDate applicationDate;
    private String status;
}