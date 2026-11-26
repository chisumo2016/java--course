package com.chisumo.java.api;

import com.chisumo.java.api.model.*;
import com.chisumo.java.domain.Book;
import com.chisumo.java.service.BookService;
import com.chisumo.java.service.ServiceLayerException;

import java.util.List;

/**
  SHOULD BE API CALL
     GET /book/{id}
 */


public class BookAPI {

  private BookService bookService = new BookService();

  //GET /book/{id} value is supplied by client
   public GetBookResponse getBook(Integer id){

       //call to BookService
       GetBookResponse response = new GetBookResponse();
       try{
           Book book = bookService.getBook(id);
           if (book == null){
               response.setStatus(ResponseStatus.NOT_FOUND);
           }else {
               response.setStatus(ResponseStatus.SUCCESS);
               response.setBook(book);
           }

       }catch(ServiceLayerException e){
           response.setStatus(ResponseStatus.FAILED);
           response.setDescription(e.toString());
       }
       return  response;
    }

    //GET /books
    public GetBooksResponse getBooks(){
        //call to BookService
        GetBooksResponse response = new GetBooksResponse();

        try{
            List<Book> books = bookService.getAllBooks();
            response.setStatus(ResponseStatus.SUCCESS);
            response.setBook(books);
        }catch(ServiceLayerException e){
            response.setStatus(ResponseStatus.FAILED);
            response.setDescription(e.toString());
        }
        return  response;
    }

    //UPDATE PUT  /books
    public CreateBookResponse createBook(CreateBookRequest request){
        //call to BookService
        CreateBookResponse response = new CreateBookResponse();

        try{
            Book book = request.getBook();
            bookService.createBook(book);
            response.setStatus(ResponseStatus.SUCCESS);
        }catch(ServiceLayerException e){
            response.setStatus(ResponseStatus.FAILED);
            response.setDescription(e.toString());
        }
        return  response;
    }

    public UpdateBookResponse updateBook(UpdateBookRequest request){
        //call to BookService
        UpdateBookResponse response = new UpdateBookResponse();

        try{
            Book book = request.getBook();
            bookService.updateBook(book);
            response.setStatus(ResponseStatus.SUCCESS);
        }catch(ServiceLayerException e){
            response.setStatus(ResponseStatus.FAILED);
            response.setDescription(e.toString());
        }
        return  response;
    }
}

