package com.example.SchoolMangementProject.dto.studentdto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentDTO {
    private  String userID;

    private String name;
    private String fatherName;
    private String motherName;
    private String major;
    private String email;
    private String phone;
    private String dateOfBirth;
    private String address;
    private String graduationYear;
    private String enrollmentDate;
    private String expectedGraduation;

}
