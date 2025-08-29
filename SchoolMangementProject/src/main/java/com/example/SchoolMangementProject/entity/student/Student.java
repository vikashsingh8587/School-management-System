package com.example.SchoolMangementProject.entity.student;

import com.example.SchoolMangementProject.entity.Photo;
import com.example.SchoolMangementProject.entity.User;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Data
@Document(collection = "students")
public class Student {
    @Id
    private String studentId;
    private String userId;
    private String photoId;
    private String academicId;
    private  String semesterId;
    private String personalInfoId;
    private String studentName;





    @DBRef
    private User user;
    @DBRef
    private Photo profileImage;
}

