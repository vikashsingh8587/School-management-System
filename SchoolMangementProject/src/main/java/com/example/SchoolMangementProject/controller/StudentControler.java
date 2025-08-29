package com.example.SchoolMangementProject.controller;



import com.example.SchoolMangementProject.dto.studentdto.StudentDTO;
import com.example.SchoolMangementProject.dto.studentdto.StudentDTOout;
import com.example.SchoolMangementProject.entity.student.SemesterResult;
import com.example.SchoolMangementProject.entity.student.Student;
import com.example.SchoolMangementProject.service.StudentService;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
@Slf4j
@Controller
@RestController
@RequestMapping("/api/students")
public class StudentControler {

    @Autowired
    private StudentService studentService;



    // Create new student

    @PostMapping(value = "/create-student", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Student> createStudent( @RequestPart("student") String student, @RequestPart("photo") MultipartFile photo) throws Exception {
       try{
           System.out.println("in create controller");
           ObjectMapper objectMapper = new ObjectMapper();
           StudentDTO st = objectMapper.readValue(student, StudentDTO.class);
           return ResponseEntity.ok(studentService.createStudent(st,photo));
       } catch (Exception e) {
           throw new RuntimeException(e);
       }
    }
//    @PostMapping("/{studentId}/semesters")
//    public ResponseEntity<SemesterResult> addSemester(@PathVariable String studentId, @RequestBody SemesterResult semesterResult) {
//        try {
//            return new ResponseEntity<>(studentService.addSemesterResult(studentId, semesterResult), HttpStatus.CREATED);
//        } catch (RuntimeException e) {
//            return ResponseEntity.notFound().build();
//        }
//    }

//    // Student ko delete karein
//    @DeleteMapping("/{studentId}")
//    public ResponseEntity<Void> deleteStudent(@PathVariable String studentId) {
//        studentService.deleteStudent(studentId);
//        return ResponseEntity.noContent().build();
//    }



    // Get all students
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/get-all-student")
    public ResponseEntity<List<Student>> getAllStudents() {
        return ResponseEntity.ok(studentService.getAllStudents());
    }

    // Get student by ID
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")

    @GetMapping("/{id}")
    public ResponseEntity<StudentDTOout> getStudentById(@PathVariable String id) {
log.info("hy in get profile ");
log.info("user id in controller"+id);
        return ResponseEntity.ok(studentService.getStudent(id));
    }
    @GetMapping("/profile")
    public ResponseEntity<?> getStudentProfile() {
        String id= SecurityContextHolder.getContext().getAuthentication().getName();
        return ResponseEntity.ok(studentService.getStudentById(id));

    }
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")

    @GetMapping("/profile/{id}")
    public ResponseEntity<?> getStudentProfile( @PathVariable String id) {

        return ResponseEntity.ok(studentService.getStudentById(id));

    }
    // Update student by ID
//    @PreAuthorize("hasRole('ADMIN')")
//    @PutMapping("/{id}")
//    public ResponseEntity<Student> updateStudent(@PathVariable String id, @RequestBody Student student) {
//        return ResponseEntity.ok(studentService.updateStudent(id, student));
//    }


}

