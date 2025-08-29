package com.example.SchoolMangementProject.repo.semesterRepo;

import com.example.SchoolMangementProject.entity.student.SemesterResult;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface SemesterRepo extends MongoRepository<SemesterResult,String> {

   List<SemesterResult> findByStudentId(String studentId);
    void deleteByStudentId(String studentId);
    Optional<SemesterResult> findByStudentIdAndSemester(String studentId, String semester);
}


