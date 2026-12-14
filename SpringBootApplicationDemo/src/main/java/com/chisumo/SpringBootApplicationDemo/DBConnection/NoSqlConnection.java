package com.chisumo.SpringBootApplicationDemo.DBConnection;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component

@ConditionalOnProperty(
        prefix ="nosqlconnection" ,
        value= "enabled" ,
        havingValue = "true",
        matchIfMissing = false)
@Profile("prod")
public class NoSqlConnection {

    @Value("${username}")
    String username;

    @Value("${password}")
    String password;

    public NoSqlConnection() {
        System.out.println("NoSqlConnection Constructor Called");
    }

    @PostConstruct
    public void init() {
        System.out.println("NoSqlConnection Init");

        System.out.println(
                "username: " + username + " | password: " + password
        );
    }
}
