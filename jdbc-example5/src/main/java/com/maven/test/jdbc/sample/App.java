package com.maven.test.jdbc.sample;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.Scanner;

public class App 
{
    public static void main( String[] args ) throws Exception
    {
    	
    	String url = "jdbc:mysql://localhost:3306/DemoDB?useSSL=false";
        String username = "root";
        String password = "admin123";
        
        Class.forName("com.mysql.cj.jdbc.Driver");

      
       Connection con = DriverManager.getConnection(url, username, password);
       
       con.setAutoCommit(false);
       
       Scanner scan = new Scanner(System.in);
       
       System.out.println("Enter the source account id : ");
       int sourceId = scan.nextInt();
       
       System.out.println("Enter the destination account id : ");
       int destinationId = scan.nextInt();
       
       System.out.println("Enter the amount to transfer: ");
       double amount = scan.nextDouble();
       
       PreparedStatement ps = con.prepareStatement(
    		   "update account set balance = balance - ? where id = ? ");
       
       //debit operation
       ps.setDouble(1, amount);
       ps.setInt(2, sourceId);
       
       int n = ps.executeUpdate();
       
     //credit operation
       ps.setDouble(1, - amount);
       ps.setInt(2, destinationId);
       
       int m = ps.executeUpdate();
       
       if (n == 1 && m == 1) {
    	   //commit 
    	   con.commit();
		
	   }else {
		   //rollback
		   con.rollback();
	   }
       
       
       con.close();
            
            
            
    }
}
