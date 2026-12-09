package com.example.BookApplication.Controller;

import com.example.BookApplication.Entity.Book;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/book")
public class BookController {

    @PostMapping("/createBook")
    public ResponseEntity  createBook(Book book) {

    }
}
