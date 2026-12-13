package com.chisumo.SpringBootApplicationDemo.DBConnection;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

//scope of this bean is singleton when the application starts
@Component
@ConditionalOnProperty(
        prefix ="sqlconnection" ,
        value= "enabled" ,
        havingValue = "true",
        matchIfMissing = false)

public class MySqlConnection {

    public MySqlConnection(){
        System.out.println("MySqlConnection Init");
    }
}
