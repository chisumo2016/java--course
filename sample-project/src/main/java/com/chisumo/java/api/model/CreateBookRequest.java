package com.chisumo.java.api.model;

import com.chisumo.java.domain.Book;

public class CreateBookRequest {

    Book book;

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }
}
