package com.chisumo.SpringBootApplicationDemo.Repository;

import com.chisumo.SpringBootApplicationDemo.Entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.orm.jpa.JpaTransactionManager;

public interface BookRepository extends JpaRepository<Book, Integer> {
    public Book findBookByTitle(String title);
}
