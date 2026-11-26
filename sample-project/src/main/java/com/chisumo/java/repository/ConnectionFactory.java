package com.chisumo.java.repository;

import java.sql.Connection;
import java.sql.SQLException;

import com.chisumo.java.utils.PropertyProvider;
import org.apache.commons.dbcp2.BasicDataSource;

public class ConnectionFactory {

    private BasicDataSource  dataSource = new BasicDataSource();

    private  PropertyProvider propertyProvider = new PropertyProvider();


    public  ConnectionFactory(){
        dataSource.setDriverClassName(propertyProvider.getDriverClass());
        dataSource.setUrl(propertyProvider.getDatabaseUrl());
        dataSource.setUsername(propertyProvider.getUsername()); //sampleUser
        dataSource.setPassword(propertyProvider.getPassword()); //password
        dataSource.setMaxTotal(propertyProvider.getMaxTotal());
        dataSource.setMaxIdle(propertyProvider.getMaxIdle());
        dataSource.setValidationQuery(propertyProvider.getValidationQuery());
    }

    public Connection getConnection() throws SQLException {
        return dataSource.getConnection();
    }
}
