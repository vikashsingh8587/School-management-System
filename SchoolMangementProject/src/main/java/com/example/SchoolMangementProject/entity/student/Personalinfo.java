package com.example.SchoolMangementProject.entity.student;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Personalinfo {
    @Id
    private String personalInfoId;
    private String userId;
    private  String name;
    private String fatherName;
    private String motherName;
    private String email;
    private String phone;
    private String address;
    private String dob;
}
