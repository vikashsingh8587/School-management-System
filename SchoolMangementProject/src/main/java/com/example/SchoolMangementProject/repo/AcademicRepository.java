package com.example.SchoolMangementProject.repo;

import com.example.SchoolMangementProject.entity.student.Academic;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface AcademicRepository extends MongoRepository<Academic, String> {
    Optional<Academic> findByStudentId(String studentId);
    void deleteByStudentId(String studentId);
}