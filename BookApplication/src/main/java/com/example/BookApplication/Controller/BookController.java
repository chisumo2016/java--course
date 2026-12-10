package com.example.BookApplication.Controller;

import com.example.BookApplication.Entity.Book;
import com.example.BookApplication.Service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/book")
public class BookController {

   private final BookService bookService;

   @Autowired //INJECT THE DEPENDENCY
    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping("/getAllBooks")
    public ResponseEntity<List<Book>> getAllBooks() {

        List<Book> books = bookService.getAllBooks();

        return ResponseEntity.ok(books);
    }

    @PostMapping("/createBook")
    public ResponseEntity<Book>  createBook(@RequestBody Book book) {
         Book saveBook = bookService.createBook(book);
         //return ResponseEntity.ok().build();
        return ResponseEntity.ok(saveBook);
    }

    @GetMapping("/getBook/{bookName}")
    public ResponseEntity<Book>  getBookByName(@PathVariable("bookName") String name) {
        final Book bookByName = bookService.getBookByName(name);
        return ResponseEntity.ok(bookByName);
    }

    @PutMapping("/updateBook")
    public ResponseEntity<Book>  updateBook(@RequestBody Book book) {
        Book updateBook = bookService.updateBook(book);
        //return ResponseEntity.ok().build();
        return ResponseEntity.ok(updateBook);
    }

    @DeleteMapping("/deleteBook/{id}")
    public ResponseEntity<Book>  deleteBook(@PathVariable("id") Integer id) {
         bookService.deleteBook(id);
         return ResponseEntity.ok().build();
    }
}
