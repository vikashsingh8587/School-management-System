package com.example.SchoolMangementProject.service;

import com.example.SchoolMangementProject.entity.student.Academic;
import com.example.SchoolMangementProject.entity.student.Personalinfo;
import com.example.SchoolMangementProject.repo.AcademicRepository;
import com.example.SchoolMangementProject.repo.PersonalInfoRepo;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
@NoArgsConstructor
public class AcademicService {
    @Autowired
    private PersonalInfoRepo personalInfoRepo;
    @Autowired
    private AcademicRepository academicRepository;

    public Academic save(Academic academic){
        return   academicRepository.save(academic);
    }

    public Academic getAcademicInfo(String academicId){
        return academicRepository.findById(academicId)
                .orElseThrow(() -> new RuntimeException(" academic Information not exists"));

    }
}
