package com.example.management.repositories;

import com.example.management.entity.Applicant;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.ListCrudRepository;

/*no impelemnration*/
public interface ApplicantCrudRepository extends ListCrudRepository<Applicant, Long> { // CrudRepository

}
