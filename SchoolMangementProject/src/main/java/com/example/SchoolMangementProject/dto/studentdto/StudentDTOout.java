package com.example.SchoolMangementProject.dto.studentdto;

import com.example.SchoolMangementProject.entity.student.Academic;
import com.example.SchoolMangementProject.entity.student.Personalinfo;
import com.example.SchoolMangementProject.entity.student.Student;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentDTOout {
    private Personalinfo personalinfo;
    private Academic academic;
    private Student student;
    private  String photoBase64;
}
