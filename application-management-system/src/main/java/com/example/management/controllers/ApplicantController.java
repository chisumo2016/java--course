package com.example.management.controllers;

import com.example.management.entity.Applicant;
import com.example.management.service.ApplicantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/applicants")
public class ApplicantController {

    @Autowired
    private ApplicantService applicantService;

    @GetMapping
    public List<Applicant> getAllApplicants() {
        return applicantService.getAllApplicants();
    }

    //save applicant (CrudRepository)
    @PostMapping
    public Applicant saveApplicant(@RequestBody  Applicant applicant) {
        return applicantService.saveApplicantCrud(applicant);
    }

    @GetMapping("/page")
    public Iterable<Applicant> getApplicantsWithPagination(
            @RequestParam int page ,
            @RequestParam int size){
        return applicantService.getApplicantsWithPagination(page,size);
    }

    @GetMapping("/getByStatus")
    public List<Applicant> getAllApplicantByStatus(@RequestParam String status) {

        return applicantService.getApplicantByStatus(status);
    }

    @GetMapping("/getByStatusAndName")
    public List<Applicant> getAllApplicantByStatusAndName(@RequestParam String name, String status) {

        return applicantService.findApplicantsByStatusAndName(name,status);
    }

    @GetMapping("/getByName")
    public List<Applicant> getApplicantByPartialName(@RequestParam String name) {

        return applicantService.getApplicantByPartialName(name);
    }
}
