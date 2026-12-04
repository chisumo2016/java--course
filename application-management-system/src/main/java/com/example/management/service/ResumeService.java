package com.example.management.service;

import com.example.management.entity.Applicant;
import com.example.management.entity.Resume;
import com.example.management.repositories.ApplicantJpaRepository;
import com.example.management.repositories.ResumeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ResumeService {
    @Autowired
    ApplicantJpaRepository applicantJpaRepository;
    @Autowired
    ResumeRepository resumeRepository;

    public Resume addResume(Long applicantId, Resume resume) {

        Optional<Applicant> applicant = applicantJpaRepository.findById(applicantId);

        if (applicant.isPresent()) {
            resume.setApplicant(applicant.get());
            return resumeRepository.save(resume);
        }else{
            throw new RuntimeException("Applicant not found with id: " + applicantId);
        }
    }
}
