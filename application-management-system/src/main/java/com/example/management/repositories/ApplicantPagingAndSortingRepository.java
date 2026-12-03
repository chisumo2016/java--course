package com.example.management.repositories;

import com.example.management.entity.Applicant;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.ListPagingAndSortingRepository;
import org.springframework.data.repository.PagingAndSortingRepository;

public interface ApplicantPagingAndSortingRepository extends ListPagingAndSortingRepository<Applicant, Long>  , CrudRepository<Applicant, Long> {
}
