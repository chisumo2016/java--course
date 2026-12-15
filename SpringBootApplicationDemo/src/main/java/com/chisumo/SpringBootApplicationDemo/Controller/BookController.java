package com.chisumo.SpringBootApplicationDemo.Controller;

import com.chisumo.SpringBootApplicationDemo.Entity.Book;
import com.chisumo.SpringBootApplicationDemo.Service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/books")
public class BookController {

      private final BookService bookService;

      @Autowired
        public BookController(BookService bookService) {
            this.bookService = bookService;
        }

    @PostMapping("/createBook")
    public ResponseEntity<Book> addBook(@RequestBody Book book) {
        Book createBook = bookService.addBook(book);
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
