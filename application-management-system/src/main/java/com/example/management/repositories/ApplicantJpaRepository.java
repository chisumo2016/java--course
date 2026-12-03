package com.example.management.repositories;

import com.example.management.entity.Applicant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ApplicantJpaRepository extends JpaRepository<Applicant, Long> {
       List<Applicant> findByStatus(String status);
       List<Applicant> findByStatusOrderByNameAsc(String status);
       //List<Applicant> findByNameAndStatus(String name ,String status);


      List<Applicant> findByStatusAndName(String status, String name);

    @Query("SELECT a FROM Applicant a WHERE a.name LIKE %:name%")
    List<Applicant> findApplicantsByPartialName(@Param("name") String name); //Query Notation
}
