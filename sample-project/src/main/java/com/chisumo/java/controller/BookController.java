package com.chisumo.java.controller;

import com.chisumo.java.api.BookAPI;
import com.chisumo.java.api.ResponseStatus;
import com.chisumo.java.api.model.*;
import com.chisumo.java.domain.Book;

import java.sql.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Scanner;

public class BookController {

    private Scanner scanner = new Scanner(System.in);


    private BookAPI api = new BookAPI();
    private SimpleDateFormat dateFormat = new SimpleDateFormat("MM/DD/YYYY");

    public int showMenu(){
        System.out.println("Welcome to the Book Management System Menu");
        System.out.println("1. Get Book");
        System.out.println("2. View all books");
        System.out.println("3. Create a new book");
        System.out.println("4. Update a book");
        System.out.println("5. Exit");
        System.out.print("Enter your choice: ");

        int choice  = scanner.nextInt();
        return choice;
    }

    public  void start(){
        int choice;
        do {
            choice = showMenu();
            if (choice == 5)
                break;

            switch (choice){
                case 1:
                    getBook();
                    break;
                case 2:
                    viewAllBooks();
                    break;
                case 3:
                    createBook();
                    break;
                case 4:
                    updateBook();
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }while (choice != 5);
    }


    private void viewAllBooks() {
        GetBooksResponse response = api.getBooks();

        if (response.getStatus() == ResponseStatus.SUCCESS)
            System.out.println("Book Details: \n" + response.getBooks());
        else
            System.out.println("Failed with status code : " + response.getStatus());
    }

    private void getBook() {
        System.out.println("Enter the book id: ");
        int id = scanner.nextInt();
        GetBookResponse response = api.getBook(id);
        if (response.getStatus() == ResponseStatus.SUCCESS)
            System.out.println("Book Details: " + response.getBook());
        else
            System.out.println("Failed with status code : " + response.getStatus());
    }

    private void createBook() {
        scanner.nextLine();
        System.out.println("Enter the Title :");
        String title = scanner.nextLine();
        System.out.println("Enter the Author :");
        String author = scanner.nextLine();
        System.out.println("Enter the ISBN :");
        String isbn = scanner.nextLine();
        System.out.println("Enter the Published Date (MM/DD/YYYY) :");
        String strPublishedDate = scanner.nextLine();
        java.util.Date dt = null;
        try {
            dt = dateFormat.parse(strPublishedDate);
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
        java.sql.Date publishedDate = new java.sql.Date(dt.getTime());
        System.out.println("Enter the Price :");
        Double price = scanner.nextDouble();

        Book book = new Book();
        book.setTitle(title);
        book.setAuthor(author);
        book.setIsbn(isbn);
        book.setPublishedDate(publishedDate);
        book.setPrice(price);

        CreateBookRequest  request = new CreateBookRequest();
        request.setBook(book);

        CreateBookResponse response = api.createBook(request);
        if (response.getStatus() == ResponseStatus.SUCCESS)
            System.out.println("Book created successfully");
        else
            System.out.println("Failed to create book with status code : " + response.getStatus());

    }

    private void updateBook() {
        scanner.nextLine();
        System.out.println("Enter the Book ID :");
        Integer id = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Enter the Title :");
        String title = scanner.nextLine();
        System.out.println("Enter the Author :");
        String author = scanner.nextLine();
        System.out.println("Enter the ISBN :");
        String isbn = scanner.nextLine();
        System.out.println("Enter the Published Date (MM/DD/YYYY) :");
        String strPublishedDate = scanner.nextLine();
        java.util.Date dt = null;
        try {
            dt = dateFormat.parse(strPublishedDate);
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
        java.sql.Date publishedDate = new java.sql.Date(dt.getTime());
        System.out.println("Enter the Price :");
        Double price = scanner.nextDouble();

        Book book = new Book();
        book.setId(id);
        book.setTitle(title);
        book.setAuthor(author);
        book.setIsbn(isbn);
        book.setPublishedDate(publishedDate);
        book.setPrice(price);

        UpdateBookRequest request = new UpdateBookRequest();
        request.setBook(book);

        UpdateBookResponse response = api.updateBook(request);
        if (response.getStatus() == ResponseStatus.SUCCESS)
            System.out.println("Book updated successfully");
        else
            System.out.println("Failed to update the  book with status code : " + response.getStatus());

    }
}
