package com.chisumo.java.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class PropertyProvider {
    private Properties props = new Properties();

    public PropertyProvider()
    {
        loadProperties();
    }

    private void loadProperties() {
       InputStream in = PropertyProvider.class.getClassLoader().getResourceAsStream("database.properties");
       if(in != null){
        try {
            props.load(in);
        } catch (IOException e) {
            e.printStackTrace();
        }finally {
            try {
                in.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
       }
    }


    public String getDriverClass(){
        return  props.getProperty("datasource.driverClassName");
    }

    public String getDatabaseUrl(){
        return  props.getProperty("datasource.url");
    }

    public String getUsername(){
        return  props.getProperty("datasource.username");
    }

    public String getPassword(){
        return  props.getProperty("datasource.password");
    }

    public int getMaxTotal(){
        return Integer.valueOf(props.getProperty("datasource.maxTotal")) ;
    }

    public int getMaxIdle(){
        return  Integer.valueOf(props.getProperty("datasource.maxIdle"));
    }

    public  String getValidationQuery(){
        return props.getProperty("datasource.validationQuery");
    }
}
