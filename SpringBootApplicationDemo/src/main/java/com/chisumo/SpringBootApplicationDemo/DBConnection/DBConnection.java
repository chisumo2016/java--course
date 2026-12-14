package com.chisumo.SpringBootApplicationDemo.DBConnection;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class DBConnection {
    @Value("${username}")
    String username;

    @Value("${password}")
    String password;

    //@Autowired(required = false)
    //MySqlConnection mySqlConnection;

    //@Autowired(required = false)
    //NoSqlConnection noSqlConnection;

    @PostConstruct //FUNC will called after the object is created
    public void init(){
        System.out.println("DBConnection init");
        System.out.println("username: "+ username + " | password: "+ password);
        //System.out.println("NoSqlConnection: "+ noSqlConnection);
    }
}
