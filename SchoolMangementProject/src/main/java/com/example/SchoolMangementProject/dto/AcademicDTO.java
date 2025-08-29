package com.example.SchoolMangementProject.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AcademicDTO {
    private  String studentID;
    private double cumulativeGpa;
    private String creditsCompleted; // "89/120"
    private String degreeProgress; // "74%"
    private List<SemesterDTO> semesterResults;
}
