package com.chisumo.java.api.model;

import com.chisumo.java.domain.Book;

import java.util.List;

public class GetBooksResponse {

    int status;
    String description;
    List<Book> book;

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<Book> getBooks() {
        return book;
    }

    public void setBook(List<Book> book) {
        this.book = book;
    }

    @Override
    public String toString() {
        return "GetBooksResponse{" +
                "status=" + status +
                ", description='" + description + '\'' +
                ", book=" + book +
                '}';
    }
}
