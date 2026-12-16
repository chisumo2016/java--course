package com.chisumo.SpringBootApplicationDemo.Service;

import com.chisumo.SpringBootApplicationDemo.Entity.Book;
import com.chisumo.SpringBootApplicationDemo.Repository.BookRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;


import java.util.List;

@Service
public class BookService {

    @Autowired
    BookRepository bookRepository;


    //@Transactional(transactionManager = "transactionManager")

    @Transactional(propagation = Propagation.REQUIRES_NEW ,isolation = Isolation.DEFAULT)
    public Book addBook(Book book) {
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
