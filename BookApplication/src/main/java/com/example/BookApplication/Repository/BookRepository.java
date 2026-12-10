package com.example.BookApplication.Repository;

import com.example.BookApplication.Entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Integer> {
    //jpa will handle the CRUD operations for us
    //Book findByTitle(String title);
    Book findByTitle(String title);
}
