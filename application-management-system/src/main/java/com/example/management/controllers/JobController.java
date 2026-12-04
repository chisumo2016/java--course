package com.example.management.controllers;

import com.example.management.entity.Applicant;
import com.example.management.entity.Job;
import com.example.management.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jobs")
public class JobController {

    @Autowired
    private JobService jobService;



    @PostMapping
    public ResponseEntity<Job> createJob(@RequestBody Job job) {
        Job createdJob = jobService.createJob(job);
        return ResponseEntity.ok(createdJob);
    }

    //Get all jobs
    @GetMapping
    public ResponseEntity<List<Job>> getAllJobs() {
        List<Job> jobs = jobService.getAllJobs();
        return ResponseEntity.ok(jobs);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Job> getJobById(@PathVariable Long id){
        Job job = jobService.getJobById(id);
        return ResponseEntity.ok(job);
    }

    @PostMapping("/add-job-to-applicant")
    public ResponseEntity<Applicant> addJobToApplicant(
            @RequestParam Long applicantId,
            @RequestParam Long jobId){
        Applicant updatedApplicant = jobService.addJobToApplicant(applicantId, jobId);
        return ResponseEntity.ok(updatedApplicant);
    }

//    @DeleteMapping("/{id}")
//    public ResponseEntity<Void> deleteJob(@PathVariable Long id){
//        jobService.deleteJob(id);
//        return ResponseEntity.noContent().build();
//    }

//    @PutMapping("/{id}")
//    public ResponseEntity<Job> updateJob(@PathVariable Long id, @RequestBody Job job){
//        Job updatedJob = jobService.updateJob(id, job);
//        return ResponseEntity.ok(updatedJob);
//    }
}
