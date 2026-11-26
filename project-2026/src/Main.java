import  java.sql.*;
/*
   1 ) Import the package java.sql
   2 ) Load and register the driver - Class.forName("com.mysql.jdbc.Driver");
   3 ) Create the connection object  -> Connection interface  class forname telusko
   4 ) Create the statement object
   5 ) Execute the query
   6 ) Process the resultset object
   7) Close the connection object


   DESIGN PATTERN
     DAO -> Data Access Object
       Create a Layer

 */

public class Main {
    public static void main(String[] args) throws Exception {

        String url = "jdbc:mysql://localhost:3306/DemoDB";
        String username = "root";
        String password = "admin123";
        //int id = 7;
        //String name = "Beatrice";


        //String query = "select name from account where id = 2";
        String query = "select * from account ";
        /*String query = "INSERT INTO `account` (`id`, `name`, `balance`)" +
                "VALUES" +
                "    (4, 'John', 140.00)," +
                "    (5, 'Bernard', 200.00)," +
                "    (6, 'Doe', 9000.00); ";**/


        //String query = "INSERT INTO `account` VALUES (?, ?, ?); ";

        Class.forName("com.mysql.cj.jdbc.Driver");; //load the static (memory
        Connection con = DriverManager.getConnection(url, username, password);
        Statement stmt = con.createStatement();//
        //PreparedStatement stmt = con.prepareStatement(query);//PrepareStatement
        //stmt.setInt(1, id);
        //stmt.setString(2, name);
        //stmt.setDouble(3, 10000.00);
        ResultSet  rs = stmt.executeQuery(query); // DDL , DML , DQL, TCL
       // int count   = stmt.executeUpdate(); // DDL , DML , DQL, TCL

       String userData ="";

        //Fetch ALL TABLE
        while (rs.next()) {
            int id = rs.getInt(1);
            String name = rs.getString(2);
            double balance = rs.getDouble(3);

            System.out.printf("id :%d , name: %s, balance : %f %n" , id , name , balance);
        }
        stmt.close();
        con.close();
    }
}
