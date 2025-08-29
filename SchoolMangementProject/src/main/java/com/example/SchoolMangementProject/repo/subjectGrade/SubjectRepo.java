package com.example.SchoolMangementProject.repo.subjectGrade;

import com.example.SchoolMangementProject.entity.subject.Subject;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface SubjectRepo extends MongoRepository<Subject,String> {

}
