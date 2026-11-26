package com.chisumo.java.repository;

import com.chisumo.java.domain.Book;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;


public class BookRepository {

    private ConnectionFactory connectionFactory = new ConnectionFactory();

    public List<Book> findByTitle(String title) throws PersistenceLayerException{

        Connection con = null;

        try {
           con = connectionFactory.getConnection();
            PreparedStatement ps = con.prepareStatement("SELECT * FROM book WHERE title  LIKE ?");
            ps.setString(1, "%" + title + "%");
            ResultSet rs = ps.executeQuery();

            List<Book> results = new ArrayList<Book>();

            while(rs.next()){
                Book book = mapToBook(rs);
                results.add(book);
            }
            return results;

        }catch (SQLException e){
            throw new PersistenceLayerException(e);
        }finally {
            close(con);
        }

    }

    public Book findById(Integer id) throws PersistenceLayerException{

        Connection con = null;

        try {
            con = connectionFactory.getConnection();
            PreparedStatement ps = con.prepareStatement("SELECT * FROM Book WHERE id =?");
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

           //one record
            if(rs.next()){
                Book book = mapToBook(rs);
                return book;
            }
            return null;

        }catch (SQLException e){
            throw new PersistenceLayerException(e);
        }finally {
            close(con);
        }

    }

    public List<Book> findAll() throws PersistenceLayerException{

        Connection con = null;

        try {
            con = connectionFactory.getConnection();
            PreparedStatement ps = con.prepareStatement("SELECT * FROM book ");

            ResultSet rs = ps.executeQuery();

            List<Book> results = new ArrayList<Book>();

            while(rs.next()){
                Book book = mapToBook(rs);
                results.add(book);
            }
            return results;

        }catch (SQLException e){
            throw new PersistenceLayerException(e);
        }finally {
            close(con);
        }

    }

    public void saveOrUpdate(Book book) throws PersistenceLayerException {

       Connection con = null;

       try {
           con = connectionFactory.getConnection();

           if (book.getId() == null){
               PreparedStatement ps1 = con.prepareStatement("INSERT INTO `Book`" +
                       "    ( `title`, `author`, `isbn`, `publishedDate`, `price`)" +
                       " VALUES (?, ?, ?, ?, ?)");

               ps1.setString(1, book.getTitle());
               ps1.setString(2, book.getAuthor());
               ps1.setString(3, book.getIsbn());
               ps1.setDate(4, book.getPublishedDate());
               ps1.setDouble(5, book.getPrice());
               ps1.executeUpdate();

               //ps1.executeUpdate();

           }else {
               PreparedStatement ps2 = con.prepareStatement("UPDATE Book SET title = ?, author = ?, isbn = ?, publishedDate = ?, price = ? WHERE id = ?");
               ps2.setString(1, book.getTitle());
               ps2.setString(2, book.getAuthor());
               ps2.setString(3, book.getIsbn());
               ps2.setDate(4, book.getPublishedDate()); //new java.sql.Date(book.getPublishedDate().getTime())
               ps2.setDouble(5, book.getPrice());
               ps2.setInt(6, book.getId());

               ps2.executeUpdate();
           }
       } catch (SQLException e) {
           throw new PersistenceLayerException(e);
       }finally {
           close(con);
       }

    }

    private Book mapToBook(ResultSet rs) throws  SQLException {
        Book book = new Book();

        book.setId(rs.getInt("id"));
        book.setTitle(rs.getString("title"));
        book.setAuthor(rs.getString("author"));
        book.setIsbn(rs.getString("isbn"));
        book.setPublishedDate(rs.getDate("publishedDate"));
        book.setPrice(rs.getDouble("price"));

        return book;
      }


    private static void close(Connection con) throws PersistenceLayerException {
        if(con != null){
            try {
                con.close();
            }catch (SQLException e){
                throw new PersistenceLayerException(e);
            }
        }
    }
}






//public BookRepository(ConnectionFactory connectionFactory) {
//    this.connectionFactory = connectionFactory;
//}