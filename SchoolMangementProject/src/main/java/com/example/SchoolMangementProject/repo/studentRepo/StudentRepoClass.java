package com.example.SchoolMangementProject.repo.studentRepo;

import com.example.SchoolMangementProject.entity.student.Student;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Repository;

@Repository
@Slf4j
public class StudentRepoClass {
    @Autowired
    private MongoTemplate mongoTemplate;
   public  Boolean saveStudent(Student student){
       Query query =new Query();
       mongoTemplate.insert(student);
       return  true;

   }
   public  Student findByUserId(String id){
       log.info("Looking for userId "+ id);

       Query query =new Query(Criteria.where("userId").is(id));
       log.info("hy in mongo class student");
       Student student=mongoTemplate.findOne(query, Student.class);
       log.info(String.valueOf(student));
       return  student;

   }
    public  Boolean deleteStudent(String id){
        Query query =new Query();
        query.addCriteria(Criteria.where("_id").is(id));
        mongoTemplate.remove(query, Student.class);
        return  true;

    }
   //count student for perticular class
   public  long count_student(String classId){
       Query  query=new Query(Criteria.where("classId").is(classId));
       return mongoTemplate.count(query, Student.class);

   }
}
