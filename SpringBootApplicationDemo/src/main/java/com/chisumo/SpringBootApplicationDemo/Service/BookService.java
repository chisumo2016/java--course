package com.chisumo.SpringBootApplicationDemo.Service;

import com.chisumo.SpringBootApplicationDemo.Entity.Book;
import com.chisumo.SpringBootApplicationDemo.Repository.BookRepository;
import org.springframework.stereotype.Service;

@Service
public class BookService {
    BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public void addBook(Book book) {

    }
}
