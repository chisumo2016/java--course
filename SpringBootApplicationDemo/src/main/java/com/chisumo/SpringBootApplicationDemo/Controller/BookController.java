package com.chisumo.SpringBootApplicationDemo.Controller;

import com.chisumo.SpringBootApplicationDemo.Entity.Book;
import com.chisumo.SpringBootApplicationDemo.Service.BookService;
import com.chisumo.SpringBootApplicationDemo.Service.FirstProgrammaticApproach;
import com.chisumo.SpringBootApplicationDemo.Service.SecondProgrammaticApproach;
import jakarta.transaction.Transactional;

import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.logging.Logger;

@RestController
@RequestMapping("/api/v1/books")
public class BookController {

      private final BookService bookService;

      private final FirstProgrammaticApproach firstProgrammaticApproach;

      private final SecondProgrammaticApproach secondProgrammaticApproach;



      @Autowired
        public BookController(BookService bookService , FirstProgrammaticApproach firstProgrammaticApproach, SecondProgrammaticApproach secondProgrammaticApproach) {
             this.bookService = bookService;
             this.firstProgrammaticApproach = firstProgrammaticApproach;
             this.secondProgrammaticApproach = secondProgrammaticApproach;
      }

    @GetMapping("/getAllBooks")
    public ResponseEntity<List<Book>> getAllBooks() {
        List<Book> books = bookService.getAllBooks();
        return ResponseEntity.ok(books);
    }

    @Transactional
    @PostMapping("/createBook")
    public ResponseEntity<Book> addBook(@RequestBody Book book) {
        Book createBook = bookService.addBook(book);

        secondProgrammaticApproach.updateUser();
        firstProgrammaticApproach.updateUser();

        return ResponseEntity.ok(createBook);
    }

    @GetMapping("/getBook/{bookName}")
    public ResponseEntity<Book> getBookByName(@PathVariable("bookName") String name) {
        final Book bookByName = bookService.getBookByName(name);
        return ResponseEntity.ok(bookByName);
    }

    @PutMapping("/updateBook")
    public ResponseEntity<Book> updateBook(@RequestBody Book book) {
        Book updatedBook = bookService.updateBook(book);
        return ResponseEntity.ok(updatedBook);
    }

    @DeleteMapping("/deleteBook/{id}")
    public ResponseEntity<Book> deleteBook(@PathVariable("id") Integer id) {
            bookService.deleteBook(id);
        return ResponseEntity.ok().build();
    }
}
