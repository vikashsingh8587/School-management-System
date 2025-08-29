package com.example.SchoolMangementProject.repo.semesterRepo;

import com.example.SchoolMangementProject.entity.student.SemesterResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class SemesterRepoClass {
    @Autowired
    private MongoTemplate mongoTemplate;
    public List<SemesterResult>findAllResult(String studentId){
        Query query =new Query(Criteria.where("studentId").is(studentId));
        return mongoTemplate.find(query, SemesterResult.class);

    }
}
