package com.chisumo.SpringBootApplicationDemo.Service;

import com.chisumo.SpringBootApplicationDemo.Controller.BookController;
import com.chisumo.SpringBootApplicationDemo.Entity.Book;
import com.chisumo.SpringBootApplicationDemo.Repository.BookRepository;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;


import java.util.List;

@Service
@Slf4j
public class BookService {

    @Autowired
    BookRepository bookRepository;

    //private static final Logger logger = LoggerFactory.getLogger(BookService.class);


    //@Transactional(transactionManager = "transactionManager")

    @Transactional(propagation = Propagation.REQUIRES_NEW ,isolation = Isolation.DEFAULT)
    public Book addBook(Book book) {
        log.info("Book added successfully DB");
        log.error("Book added successfully DB");
        log.warn("Book added successfully DB");
        log.debug("Book added successfully DB");
        log.trace("Book added successfully DB");
       return bookRepository.save(book);
    }

    public Book getBookByName(String name) {
        return bookRepository.findBookByTitle(name);
    }

    public Book updateBook(Book book) {
        return bookRepository.save(book);
    }

    public void deleteBook(Integer id) {

        bookRepository.deleteById(id);
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    private ResponseEntity<Void> getBookHeaedersByID(){
        return ResponseEntity.ok().build();
    }
}
