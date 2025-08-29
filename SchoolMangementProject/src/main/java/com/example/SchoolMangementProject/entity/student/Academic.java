package com.example.SchoolMangementProject.entity.student;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "academic")
public class Academic {
    @Id
    private String academicId;
    private String studentId; // Student se link karne ke liye
    private  String major;
    private  String yearofgradu;
    private  String enrollementDate;
    private  String expectedCompletion;

    private List<String> enrolledSubjects;

}
