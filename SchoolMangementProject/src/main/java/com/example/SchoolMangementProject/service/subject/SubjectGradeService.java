package com.example.SchoolMangementProject.service.subject;

import com.example.SchoolMangementProject.entity.subject.SubjectGrade;

import com.example.SchoolMangementProject.repo.subjectGrade.SubjectGradeReop;
import com.example.SchoolMangementProject.repo.subjectGrade.SubjectGradeRepository;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
@NoArgsConstructor
public class SubjectGradeService {
@Autowired
private SubjectGradeRepository subjectGradeRepository;
@Autowired
private SubjectGradeReop subjectGradeReop;
    public SubjectGrade saveGrade(SubjectGrade s){
        return  subjectGradeRepository.save(s);
    }

    public SubjectGrade getGrade(String subjectId){
        return subjectGradeReop.findbySubjectId(subjectId);
    }

   
}
