package com.example.management.service;

import com.example.management.entity.Applicant;
import com.example.management.entity.Job;
import com.example.management.repositories.ApplicantJpaRepository;
import com.example.management.repositories.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.Optional;

@Service
public class JobService {

    @Autowired
    private JobRepository jobRepository;

    @Autowired
    private ApplicantJpaRepository applicantRepository;

    public Job createJob(Job job) {
        return jobRepository.save(job);
    }

    public Applicant addJobToApplicant(Long applicantId , Long jobId){

        Optional<Applicant> applicant = applicantRepository.findById(applicantId);
        Optional<Job> job = jobRepository.findById(jobId);

        if (applicant.isPresent() && job.isPresent()){
            applicant.get().getJobs().add(job.get());
            applicantRepository.save(applicant.get());
            return applicant.get();

        }else {
            throw  new IllegalArgumentException("Applicant or Job not found");
        }

    }

    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }

    public Job getJobById(Long id) {

        return jobRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Job not found with ID: " + id)
                );
    }
}
