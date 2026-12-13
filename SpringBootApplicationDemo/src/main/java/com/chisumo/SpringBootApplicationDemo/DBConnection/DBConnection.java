package com.chisumo.SpringBootApplicationDemo.DBConnection;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class DBConnection {

    @Autowired(required = false)
    MySqlConnection mySqlConnection;

    @Autowired(required = false)
    NoSqlConnection noSqlConnection;

    @PostConstruct //FUNC will called after the object is created
    public void init(){
        System.out.println("DBConnection init");
        System.out.println("MySqlConnection: "+ mySqlConnection);
        System.out.println("NoSqlConnection: "+ noSqlConnection);
    }
}
