package com.example.SchoolMangementProject.repo;

import com.example.SchoolMangementProject.entity.student.Personalinfo;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface PersonalInfoRepo  extends MongoRepository<Personalinfo,String> {
    @Override
    Optional<Personalinfo> findById(String s);
}
