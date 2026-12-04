package com.example.management.service;

import com.example.management.entity.Applicant;

import com.example.management.entity.Application;
import com.example.management.entity.Resume;
import com.example.management.repositories.ApplicantCrudRepository;
import com.example.management.repositories.ApplicantJpaRepository;
import com.example.management.repositories.ApplicantPagingAndSortingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
/*At this stage we're going to implement the ApplicantService class*/

@Service
public class ApplicantService {

    @Autowired
    private ApplicantCrudRepository applicantCrudRepository;

    @Autowired
    private ApplicantPagingAndSortingRepository applicantPagingAndSortingRepository;

    @Autowired
    private ApplicantJpaRepository applicantJpaRepository;

    public List<Applicant> getAllApplicants() {
        return applicantCrudRepository.findAll();
    }

    public List<Applicant> getApplicantByStatus(String status) {
        return applicantJpaRepository.findByStatus(status);

    }

    public List<Applicant> findApplicantsByStatus(String status){
        return applicantJpaRepository.findByStatus(status);
        //return applicantJpaRepository.findByStatusOrderByNameAsc(name,status);
    }

    public List<Applicant> findApplicantsByStatusAndOrderByNameAsc(String status){
        return applicantJpaRepository.findByStatusOrderByNameAsc(status);
    }

    public List<Applicant> getApplicantByPartialName(String name){

        return applicantJpaRepository.findApplicantsByPartialName(name);
    }

    public List<Applicant> findApplicantsByStatusAndName(String status,String name){
        return applicantJpaRepository.findByStatusAndName(status,name);
    }


    public Applicant saveApplicantCrud(Applicant applicant) {
        /**Resume will be added first because of cascade one- one*/
        Resume resume = applicant.getResume();

        if (resume != null){
            resume.setApplicant(applicant);
        }

        // One-to-Many: Associate Applications with Applicant
        List<Application> applications = applicant.getApplications();

        //One to many
        if (applications != null){
            for (Application application : applications) {
                application.setApplicant(applicant);
            }
        }
       return applicantCrudRepository.save(applicant);
        //return null;
    }


    public Iterable<Applicant> getApplicantsWithPagination(int page , int size){

        return applicantPagingAndSortingRepository.findAll(PageRequest.of(page,size));

    }
}
