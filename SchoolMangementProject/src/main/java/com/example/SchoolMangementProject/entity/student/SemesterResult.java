package com.example.SchoolMangementProject.entity.student;

import com.example.SchoolMangementProject.entity.subject.Subject;
import com.example.SchoolMangementProject.entity.subject.SubjectGrade;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "semester")
public class SemesterResult {
    @Id
    private String id;
    private String studentId;
    private String academicId;
    private String semester;

    private int totalCredits; // Calculate hone ke baad
    private double gpa;       // Calculate hone ke baad
    private String achievement; // Jaise "Pass", "Fail"


    private List<SubjectGrade> subjectGrades;
}

