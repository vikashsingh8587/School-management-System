package com.example.SchoolMangementProject.controller;



import com.example.SchoolMangementProject.entity.Student;
import com.example.SchoolMangementProject.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Controller
@RestController
@RequestMapping("/api/students")
public class StudentControler {

    @Autowired
    private StudentService studentService;



    // Create new student

    @PostMapping(value = "/create-student", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Student> createStudent( @RequestParam("student") Student student, @RequestParam("photo") MultipartFile photo) throws Exception {
       try{
           System.out.println("in create controller");
           return ResponseEntity.ok(studentService.createStudent(student,photo));
       } catch (Exception e) {
           throw new RuntimeException(e);
       }
    }

    // Get all students
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/get-all-student")
    public ResponseEntity<List<Student>> getAllStudents() {
        return ResponseEntity.ok(studentService.getAllStudents());
    }

    // Get student by ID
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")

    @GetMapping("/{id}")
    public ResponseEntity<?> getStudentById(@PathVariable String id) {

        return ResponseEntity.ok(studentService.getStudentById(id));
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
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable String id, @RequestBody Student student) {
        return ResponseEntity.ok(studentService.updateStudent(id, student));
    }

    // Delete student by ID
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable String id) {
        studentService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }
}

