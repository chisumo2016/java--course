package com.chisumo.java.domain;

import java.sql.Date;

public class Book {

    private Integer id;
    private String title;
    private String author;
    private String isbn;
    private Date publishedDate;
    private Double price;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public Date getPublishedDate() {

        return publishedDate;
    }

    public void setPublishedDate(Date publishedDate) {

        this.publishedDate = publishedDate;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Book[\n" +
                "  id=" + id + ",\n" +
                "  title='" + title + "',\n" +
                "  author='" + author + "',\n" +
                "  isbn='" + isbn + "',\n" +
                "  publishedDate=" + publishedDate + ",\n" +
                "  price=" + price + "\n" +
                "]";
    }
}
