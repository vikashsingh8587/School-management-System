package com.example.SchoolMangementProject.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SemesterDTO {
    private  String studentID;
    private String semester; // e.g., "Fall 2023"
    private int credits;
    private String achievement; // e.g., "Dean's List"
    private double gpa;
}
