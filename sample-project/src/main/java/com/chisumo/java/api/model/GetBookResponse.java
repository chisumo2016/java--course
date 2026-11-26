package com.chisumo.java.api.model;

import com.chisumo.java.domain.Book;

public class GetBookResponse {

    int status;
    String description;

    Book book;

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status= status;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    @Override
    public String toString() {
        return "GetBookResponse [" +
                "status=" + status +
                ", description='" + description + '\'' +
                ", book=" + book +
                ']';
    }

}
