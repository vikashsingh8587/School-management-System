package com.example.SchoolMangementProject.service.subject;

import com.example.SchoolMangementProject.entity.subject.Subject;
import com.example.SchoolMangementProject.repo.subjectGrade.SubjectRepo;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Data
@AllArgsConstructor
@Service
public class SubjectService {

    @Autowired
    private final SubjectRepo subjectRepository;

    public Subject createSubject(Subject s) {
        return subjectRepository.save(s);
    }

    public List<Subject> getAllSubjects() {
        return subjectRepository.findAll();
    }

    public Subject getSubjectById(String id) {
        return subjectRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Subject not found"));
    }


    public Subject updateSubject(String id, Subject updatedSubject) {
        Subject existing = getSubjectById(id);
        existing.setName(updatedSubject.getName());
        existing.setCredit(updatedSubject.getCredit());
        return subjectRepository.save(existing);
    }

    public void deleteSubject(String id) {
        subjectRepository.deleteById(id);
    }

}
