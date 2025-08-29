package com.example.SchoolMangementProject.service;

import com.example.SchoolMangementProject.dto.studentdto.StudentDTO;
import com.example.SchoolMangementProject.dto.studentdto.StudentDTOout;
import com.example.SchoolMangementProject.entity.Photo;
import com.example.SchoolMangementProject.entity.student.Academic;
import com.example.SchoolMangementProject.entity.student.Personalinfo;
import com.example.SchoolMangementProject.entity.student.Student;
import com.example.SchoolMangementProject.repo.*;
import com.example.SchoolMangementProject.repo.semesterRepo.SemesterRepo;
import com.example.SchoolMangementProject.repo.studentRepo.StudentRepo;
import com.example.SchoolMangementProject.repo.studentRepo.StudentRepoClass;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.Base64;
import java.util.List;
import java.util.Optional;
@Slf4j
@Data
@Service
@RequiredArgsConstructor
public class StudentService {
    @Autowired
    private StudentRepo studentRepo;
    @Autowired
    private StudentRepoClass studentRepoClass;
    @Autowired
    private  SequenceGenerator sequenceGenerator;
    @Autowired
    private  PhotoService photoService;
    @Autowired
    private  AcademicService academicService;
    @Autowired
    private PersonalInfoService personalInfoService;
    @Autowired
    private SemesterRepo semesterRepo;


    @Autowired
    private UserRepo userRepo;


    // Create Student
    @Transactional
    public Student createStudent(StudentDTO studentdto, MultipartFile profileImage)throws Exception {
        boolean flag =userRepo.existsById(studentdto.getUserID());
        if(!flag){
            throw  new RuntimeException("user Id are not exits");
        }
        long seq=sequenceGenerator.generateSequence("student_Sequence");
        String stuId=String.format("ST%03d",seq);
        String photo= photoService.savePhoto(profileImage);
        Student st=new Student();
        st.setPhotoId(photo);
        st.setStudentId(stuId);
        st.setUserId(studentdto.getUserID());
         //Academic info
        Academic ac=new Academic();
        long a=sequenceGenerator.generateSequence("academic_Sequence");
        String acid=String.format("ac%03d",a);
        ac.setAcademicId(acid);
        st.setAcademicId(acid);
        ac.setStudentId(stuId);
        ac.setMajor(studentdto.getMajor());
        ac.setYearofgradu(studentdto.getGraduationYear());
        ac.setExpectedCompletion(studentdto.getExpectedGraduation());
        ac.setEnrollementDate(studentdto.getEnrollmentDate());

        //personalInfo
        Personalinfo personalinfo= new Personalinfo();
        long p=sequenceGenerator.generateSequence("student_Sequence");
        String ps=String.format("ST%03d",p);
        personalinfo.setPersonalInfoId(ps);
        st.setPersonalInfoId(ps);
        personalinfo.setAddress(studentdto.getAddress());
        personalinfo.setDob(studentdto.getDateOfBirth());
        personalinfo.setUserId(studentdto.getUserID());
        personalinfo.setPhone(studentdto.getPhone());
        personalinfo.setFatherName(studentdto.getFatherName());
        personalinfo.setMotherName(studentdto.getMotherName());
        personalinfo.setEmail(studentdto.getEmail());
        academicService.save(ac);
        personalInfoService.save(personalinfo);


        return studentRepo.save(st);
    }




    public StudentDTOout getStudent(String userId) {
log.info("hy in serve student");
        Student student = studentRepoClass.findByUserId(userId);
        if(student==null)throw  new RuntimeException("student not found");
log.info("feacht student done");



        Academic academic = null;
        if (student.getAcademicId() != null) {
            academic = academicService.getAcademicInfo(student.getAcademicId());
        }

        Personalinfo personalinfo = null;
        if (student.getPersonalInfoId() != null) {
            personalinfo = personalInfoService.getPersonalInfo(student.getPersonalInfoId());
        }
        log.info("feach academic student done");
        String base64Photo = null;
        if (student.getPhotoId() != null) {
            Photo photo = photoService.getPhoto(student.getPhotoId());
            if (photo != null && photo.getImageData() != null) {
                base64Photo = Base64.getEncoder().encodeToString(photo.getImageData());
            }
        }

        StudentDTOout dto = new StudentDTOout();
        dto.setStudent(student);
        dto.setAcademic(academic);
        dto.setPersonalinfo(personalinfo);
        dto.setPhotoBase64(base64Photo);


        System.out.println(dto);

        return dto;
    }

    //change krna h
@Transactional
//public SemesterResult addSemesterResult(String studentId,SemesterResult semesterResult){
//      studentRepo.findById(studentId).orElseThrow(()->new RuntimeException("Student not found"));
//      semesterResult.setStudentId(studentId);
//      SemesterResult saveResult= semesterRepo.save(semesterResult);
//      updataAcademicSummary(studentId);
//      return  saveResult;
//}
//change karna h
//private  void updataAcademicSummary(String studentid){
//        List<SemesterResult>results= semesterRepo.findByStudentId(studentid);
//    int totalCredits = results.stream().mapToInt(SemesterResult::getCredits).sum();
//
//    double totalGradePoints = results.stream()
//            .mapToDouble(r -> r.getGpa() * r.getCredits())
//            .sum();
//    double cumulativeGpa = (totalCredits == 0) ? 0 : totalGradePoints / totalCredits;
//    Academic academic=academicRepository.findByStudentId(studentid).orElseThrow(()->new RuntimeException("Accademic summary not found"));
////    academic.setTotalCreditsCompleted(totalCredits);
////    academic.setCumulativeGpa(Math.round(cumulativeGpa * 100.0) / 100.0);
//    academicRepository.save(academic);
//}


    // Get All Students
    public List<Student> getAllStudents() {
        return studentRepo.findAll();
    }

    // Get Student by ID
    public Optional<Student> getStudentById(String id) {
        return studentRepo.findById(id);
    }

    // Update Student
//    public Student updateStudent(String id, Student updatedStudent) {
//        return studentRepo.findById(id)
//                .map(student -> {
//                    student.setRollNo(updatedStudent.getRollNo());
//                    student.setFirstName(updatedStudent.getFirstName());
//                    student.setLastName(updatedStudent.getLastName());
//                    student.setEmail(updatedStudent.getEmail());
//                    student.setPhone(updatedStudent.getPhone());
//                    student.setAddress(updatedStudent.getAddress());
//                    student.setClazz(updatedStudent.getClazz());
//                    student.setSection(updatedStudent.getSection());
//                    student.setDob(updatedStudent.getDob());
//                    student.setProfileImage(updatedStudent.getProfileImage());
//                    student.setEnrolledSubjects(updatedStudent.getEnrolledSubjects());
//                    return studentRepo.save(student);
//                }).orElseThrow(() -> new RuntimeException("Student not found with id: " + id));
//    }

    // Delete Student
//    @Transactional
//    public void deleteStudent(String studentId) {
//        studentRepo.deleteByStudentId(studentId);
//        academicRepository.deleteByStudentId(studentId);
//       semesterRepo.deleteByStudentId(studentId);
//    }

    // Search by name
//    public List<Student> searchStudentsByName(String name) {
//        return studentRepo.findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(name, name);
//    }


    // Search by class
  //  public List<Student> getStudentsByClass(String clazz) {
       // return studentRepo.findByClazz(clazz);
   // }
}

