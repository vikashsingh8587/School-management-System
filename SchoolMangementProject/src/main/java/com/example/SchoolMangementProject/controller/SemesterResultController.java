package com.example.SchoolMangementProject.controller;

import com.example.SchoolMangementProject.entity.student.SemesterResult;
import com.example.SchoolMangementProject.entity.student.Student;
import com.example.SchoolMangementProject.service.SemesterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RestController
@RequestMapping("/semester")
public class SemesterResultController {
    @Autowired
    private SemesterService semesterService;
    @PostMapping("/save-result")
    public ResponseEntity<?>save(@RequestBody SemesterResult semesterResult){
        return  ResponseEntity.ok(semesterService.createSemesterResult(semesterResult));
    }

    @GetMapping("/get-all-result/{studentId}")
    public ResponseEntity<List<SemesterResult>>getAllSemesterResult(@PathVariable String studentId){
        return  ResponseEntity.ok(semesterService.getResultsByStudentId(studentId));
    }
    @PutMapping("/update-result/{resultId}")
    public  ResponseEntity<?>updateResult(@RequestBody SemesterResult  semesterResult,@PathVariable String ResultId, @RequestBody String studentId) {
        return  ResponseEntity.ok(semesterService.updateResult(semesterResult,ResultId,studentId));
    }
}
