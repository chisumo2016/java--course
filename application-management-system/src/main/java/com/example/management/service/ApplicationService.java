package com.example.management.service;

import com.example.management.entity.Applicant;
import com.example.management.entity.Application;
import com.example.management.repositories.ApplicantJpaRepository;
import com.example.management.repositories.ApplicationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ApplicationService {

    @Autowired
    ApplicantJpaRepository applicantJpaRepository;

    @Autowired
    private ApplicationRepository applicationRepository;

    public Application saveApplication(Long applicantId ,Application application) {
        Optional<Applicant> applicantOptional =  applicantJpaRepository.findById(applicantId);
        if (applicantOptional.isPresent()) {
            Applicant applicant = applicantOptional.get();
            application.setApplicant(applicant);
            return applicationRepository.save(application);
        } else {
            throw new RuntimeException("Applicant not found with id: " + applicantId);
        }
    }


}
