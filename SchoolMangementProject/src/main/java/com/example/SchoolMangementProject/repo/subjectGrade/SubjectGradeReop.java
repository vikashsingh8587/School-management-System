package com.example.SchoolMangementProject.repo.subjectGrade;

import com.example.SchoolMangementProject.entity.subject.SubjectGrade;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
@Slf4j

public class SubjectGradeReop  {
    @Autowired
    private MongoTemplate mongoTemplate;
    public SubjectGrade findbySubjectId(String id){
        Query query =new Query(Criteria.where("subjectId").is(id));
        log.info("hy in mongo class subjectGrade");
        SubjectGrade subjectGrade=mongoTemplate.findOne(query, SubjectGrade.class);
        log.info(String.valueOf(subjectGrade));
        return subjectGrade;

    }

    public static interface SubjectGradeRepo extends MongoRepository<SubjectGrade,String> {
    }
}
