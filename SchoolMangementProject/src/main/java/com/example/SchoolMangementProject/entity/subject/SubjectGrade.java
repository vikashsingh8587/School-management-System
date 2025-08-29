package com.example.SchoolMangementProject.entity.subject;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SubjectGrade {
    @Id
    private String subjectId;
    private String name;
    private int credit;         // Subject ke credits (4)
    private String grade;       // Student ko mila grade ("A", "B", etc.)
    private  boolean backlogs;
    private String teacherId;   // Kis teacher ne padhaya ("T001")
}