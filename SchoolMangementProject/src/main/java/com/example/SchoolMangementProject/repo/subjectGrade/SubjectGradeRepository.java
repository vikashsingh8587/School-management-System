package com.example.SchoolMangementProject.repo.subjectGrade;

import com.example.SchoolMangementProject.entity.subject.SubjectGrade;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SubjectGradeRepository extends MongoRepository<SubjectGrade,String> {
}
