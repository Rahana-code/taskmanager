package com.example.task.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class JobRequestDTO {

    private String companyName;
    private String position;
    private String status;
    private String password;
}