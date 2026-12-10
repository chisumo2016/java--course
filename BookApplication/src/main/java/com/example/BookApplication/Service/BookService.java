package com.example.BookApplication.Service;

import com.example.BookApplication.Entity.Book;
import com.example.BookApplication.Repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

     /*Field inject*/
    @Autowired
    BookRepository bookRepository;

    public Book createBook(Book book) {
        return  bookRepository.save(book);
    }

    public Book getBookByName(String name) {
        return bookRepository.findByTitle(name);

//        Book book = bookRepository.findByTitle(name);
//
//        System.out.println("Book returned: " + book);
//
//        return book;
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
}
