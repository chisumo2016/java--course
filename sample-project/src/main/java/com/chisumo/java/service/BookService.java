package com.chisumo.java.service;

import com.chisumo.java.domain.Book;
import com.chisumo.java.repository.BookRepository;
import com.chisumo.java.repository.PersistenceLayerException;

import java.util.List;

/*
   Service is very complex operations
     purchaseBook(...)
         update stock(...)
         add sales entry(...)
         mailService.sendNotification(...)
 */
public class BookService {
 // bookRepository is dependency on BookService
    private BookRepository bookRepository = new BookRepository();


    public Book getBook(Integer id) throws ServiceLayerException{
        try {
            return bookRepository.findById(id);
        } catch (PersistenceLayerException e) {
            throw new ServiceLayerException(e);
        }
    }

    public List<Book> getAllBooks() throws  ServiceLayerException{
        try {
            return bookRepository.findAll();
        } catch (PersistenceLayerException e) {
            throw new ServiceLayerException(e);
        }
    }

    public void createBook(Book book) throws  ServiceLayerException {
        try {
            bookRepository.saveOrUpdate(book);
        } catch (PersistenceLayerException e) {
            throw new ServiceLayerException(e);
        }
    }

    public void updateBook(Book book)  throws  ServiceLayerException{
        try {
            bookRepository.saveOrUpdate(book);
        } catch (PersistenceLayerException e) {
            throw new ServiceLayerException(e);
        }
    }

}
/*
    why is the exception translation layer important ?
     To decouple the service layer from the persistence layer
               from low level to high level


               API (Controller layer)
               Service layer
               Persistence layer

                API (Controller layer) - Persistence layer - Tight Coupling
                Service layer - Persistence layer - Loose Coupling
                API (Controller layer) - Service layer - ServiceLayerException
                Service layer - Persistence layer - Loose Coupling
  */
