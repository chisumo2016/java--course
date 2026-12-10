package com.maven.test.jdbc.sample;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Types;


public class App 
{
    public static void main( String[] args ) throws Exception
    {
    	String url = "jdbc:mysql://localhost:3306/DemoDB?useSSL=false";
        String username = "root";
        String password = "admin123";
        
        Class.forName("com.mysql.cj.jdbc.Driver");

      
       Connection con = DriverManager.getConnection(url, username, password);
       
       //CallableStatement - It allow to call the store procedure
//       CallableStatement cs1 = con.prepareCall("{call MyInsertProc(? , ?, ?) }");
//       cs1.setInt(1, 99);
//       cs1.setString(2, "demoabc");
//       cs1.setDouble(3, 9999);
//       cs1.execute();
       
       CallableStatement cs2 = con.prepareCall("{call GetBal(? , ?) }"); // in and out
       cs2.setInt(1, 2);
       cs2.registerOutParameter(2, Types.NUMERIC);
       cs2.execute();
       
       Double balance = cs2.getDouble(2);
       
       System.out.println("Obtained balance - " + balance);
       
       
       con.close();
    }
}
