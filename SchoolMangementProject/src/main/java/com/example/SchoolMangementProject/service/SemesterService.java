package com.example.SchoolMangementProject.service;

import com.example.SchoolMangementProject.entity.student.SemesterResult;

import com.example.SchoolMangementProject.entity.subject.SubjectGrade;
import com.example.SchoolMangementProject.repo.semesterRepo.SemesterRepo;

import com.example.SchoolMangementProject.repo.semesterRepo.SemesterRepoClass;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SemesterService {

    @Autowired
    private SemesterRepo semesterResultRepository;
    @Autowired
    private SemesterRepoClass semesterRepoClass;
    @Autowired
    private SequenceGenerator sequenceGenerator;

    // Naya semester result create karne ke liye
    public SemesterResult createSemesterResult(SemesterResult semesterResult) {
        long p=sequenceGenerator.generateSequence("semesterResult_Sequence");
        String ps=String.format("SEM%03d",p);
        semesterResult.setTotalCredits(0);
        semesterResult.setGpa(0.0);


        return semesterResultRepository.save(semesterResult);
    }

    // Ek student ke saare results get karne ke liye
    public List<SemesterResult> getResultsByStudentId(String studentId) {
        return semesterResultRepository.findByStudentId(studentId);
    }

    // GPA aur total credits calculate aur save karne ke liye
    public SemesterResult calculateAndSaveGpa(String semesterResultId) {
        SemesterResult result = semesterResultRepository.findById(semesterResultId)
                .orElseThrow(() -> new RuntimeException("Result not found with ID: " + semesterResultId));

        double totalPoints = 0.0;
        int totalCredits = 0;

        for (SubjectGrade sg : result.getSubjectGrades()) {
            totalCredits += sg.getCredit();
            totalPoints += convertGradeToPoints(sg.getGrade()) * sg.getCredit();
        }

        double gpa = (totalCredits > 0) ? (totalPoints / totalCredits) : 0.0;

        result.setTotalCredits(totalCredits);
        result.setGpa(Math.round(gpa * 100.0) / 100.0); // GPA ko 2 decimal places tak round off kar diya

        if (gpa >= 2.0) {
            result.setAchievement("Pass");
        } else {
            result.setAchievement("Fail");
        }

        return semesterResultRepository.save(result);
    }
public  SemesterResult updateResult(SemesterResult s, String resultid,String studentId){
        SemesterResult result= semesterResultRepository.findById(resultid)
                .orElseThrow(() -> new RuntimeException(" result are not exist not exists"));
        s.setStudentId(studentId);
        return calculateAndSaveGpa(resultid);

}
public  double calculateSGPA(String studentId,String semesterId){
        SemesterResult result= semesterResultRepository.findById(semesterId).orElseThrow(() -> new RuntimeException("theire are not semester id exits"));

        int totalGradepoint=0;
        int totalPoint=0;
        for(SubjectGrade sub:result.getSubjectGrades()){
           totalGradepoint+=(sub.getCredit()*convertGradeToPoints(sub.getGrade()));
           totalPoint+= sub.getCredit();
        }

        return ((double) totalGradepoint /totalPoint);

}

public double calculateCGPA(String studentId){
        List<SemesterResult>ss=semesterRepoClass.findAllResult(studentId);
        double totalWeightedsgpa=0.0;
        int totalCredit=0;
        for(SemesterResult s:ss){
            totalWeightedsgpa+=s.getGpa()*s.getTotalCredits();
            totalCredit+=s.getTotalCredits();
        }
        if(totalCredit==0) return 0.0;
        return  (totalWeightedsgpa/totalCredit);

}
    // Helper method: Grade ko points mein badalne ke liye
    private int  convertGradeToPoints(String grade) {
        if (grade == null) return 0;
        switch (grade.toUpperCase()) {
            case "A+": return 10;
            case "A": return 9;
            case "B+": return 8;
            case "B": return 7;
            case "C+": return 6;
            case "C": return 5;
            case "D": return 1;
            default: return 0;
        }
    }
}