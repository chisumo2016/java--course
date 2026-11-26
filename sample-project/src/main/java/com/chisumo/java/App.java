package com.chisumo.java;

import com.chisumo.java.api.BookAPI;
import com.chisumo.java.api.model.*;
import com.chisumo.java.controller.BookController;
import com.chisumo.java.domain.Book;
import com.chisumo.java.repository.BookRepository;
import com.chisumo.java.repository.PersistenceLayerException;
import com.chisumo.java.service.BookService;

import java.util.List;

/**
    View Layer(UI) AND client
      API Layer
      Service Layer
      Persistence Layer

        DB

     ?
     BooksAPI
     BookAPI
     BookService
     BookRepository
         BookDB

 View Layer
    Common pattern is MVC (Model View Controller)


         View
         Controller
         Model
         Book Api

     USER -->click --->EditBookView ---request -> BookController -> initiate the api call -----Book API
         success ---> BookListView --->fail -> send back -->EditBookView

    IN BETWEEN THE MODEL IS THERE TO EXCHANGE DATA

 */
public class App 
{
    public static void main( String[] args ) throws Exception { //PersistenceLayerException
        BookController controller = new BookController();
        controller.start();
    }
}


//        BookRepository repository = new BookRepository();
//        List<Book> books = repository.findByTitle("java");
//        for (Book b : books) {
//            System.out.println(b);
//        }
//
//        Book newBook = new Book();
//
//        //System.out.println(newBook);
//
//        newBook.setId(2);
//        newBook.setTitle("css3");
//        newBook.setAuthor("chisumo");
//        newBook.setIsbn("isbn123");
//        newBook.setPublishedDate(new java.sql.Date(new java.util.Date().getTime()));
//        newBook.setPrice(100.00);
//
//
//        //System.out.println(newBook);
//
//        repository.saveOrUpdate(newBook);

//check if the book service works
//        BookService bookService = new BookService();
//        Book book = bookService.getBook(1);
//        System.out.println(book);

// Test API
//BookAPI api = new BookAPI();
//GetBookResponse response = api.getBook(1);
//System.out.println(response);

//GetBooksResponse response1 = api.getBooks();
//System.out.println(response1);


//      CreateBookRequest request = new CreateBookRequest();
//       Book newBook = new Book();
//        //newBook.setId(2);
//        newBook.setTitle("JPA");
//        newBook.setAuthor("John Doe");
//        newBook.setIsbn("isbn124");
//        newBook.setPublishedDate(new java.sql.Date(new java.util.Date().getTime()));
//        newBook.setPrice(356.78);
//        request.setBook(newBook);
//
//       CreateBookResponse response = api.createBook(request);
//       System.out.println(response);


