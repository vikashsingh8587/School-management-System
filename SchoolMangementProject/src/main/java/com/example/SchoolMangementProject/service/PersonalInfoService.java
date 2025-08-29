package com.example.SchoolMangementProject.service;

import com.example.SchoolMangementProject.entity.student.Personalinfo;
import com.example.SchoolMangementProject.repo.PersonalInfoRepo;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@AllArgsConstructor
@NoArgsConstructor
@Slf4j
public class PersonalInfoService {
    @Autowired
    private PersonalInfoRepo personalInfoRepo;

    public Personalinfo save(Personalinfo personalinfo){
      return   personalInfoRepo.save(personalinfo);
    }

    public  Personalinfo getPersonalInfo(String personalId){
        return personalInfoRepo.findById(personalId)
                .orElseThrow(() -> new RuntimeException("Information not exists"));

    }

}
