package com.example.SchoolMangementProject.repo.studentRepo;

import com.example.SchoolMangementProject.entity.student.Student;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface StudentRepo extends MongoRepository<Student, String> {

  // List<Student> findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(String name, String name1);

    @Override
    Optional<Student> findById(String studentId);

    void deleteByStudentId(String studentId);
}
