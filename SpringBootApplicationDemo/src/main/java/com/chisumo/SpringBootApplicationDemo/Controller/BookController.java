package com.chisumo.SpringBootApplicationDemo.Controller;

import com.chisumo.SpringBootApplicationDemo.Entity.Book;
import com.chisumo.SpringBootApplicationDemo.Service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/books")
public class BookController {

      private final BookService bookService;

      @Autowired
        public BookController(BookService bookService) {
            this.bookService = bookService;
        }

    @PostMapping("/addBook")
    public ResponseEntity addBook(@RequestBody Book book) {
        bookService.addBook(book);
        return ResponseEntity.ok().build();
    }
}
