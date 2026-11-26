## JDBC
    CONNECTIONS STEPS 

    1:  Import the package  .  (java.sql.*)
    2:  A) Load  the driver.
             Mysql driver : com.mysql.jdbc.Driver
             Where ? mysql-connector-java-8.0.13-bin.jar
        B)  Register the driver.
               class.forName("com.mysql.jdbc.Driver") 
    3:  Establish the connection.
            instantiance the interface -> Connection
    4:  Create the statement.
            Statement stmt = con.createStatement();
            PreparedStatement pstmt = con.prepareStatement("insert into emp values(?,?,?)");
            CollableStatement cstmt = con.prepareCall("{call emp_proc(?,?,?)}");
    5:  Execute the query.
            stmt.executeQuery("select * from emp");
    6:  Process the result.
            ResultSet rs = stmt.executeQuery("select * from emp");  
    7:  Close statement

    getConnection -static method

      1) import java.sql.*;

            public class Main {
            public static void main(String[] args) {

        2b)     Class.forName("com.mysql.jdbc.Driver");
         3)     Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/empdb","root","root");
         4)    Statement stmt = con.createStatement();
         5)   ResultSet rs = stmt.executeQuery("select * from emp");
         6)    rs.next(); 1) shift the pointer 2) It will check if u have the next row

               while(rs.next()){
                  System.out.println(rs.getInt(1)  + "    " +  rs.getString(2));
                }
                 
          7)    rs.close();
             
            con.close();
                        
        }
    }

        ResultSet  hold below table
         rollno    name
         1          Navin
         2          Raj
         3          Mona


        SQL 
            DDL (Create a structure on the table )
            DML  (Insert, Update, Delete)
            DQL  (Select)


        rs.next();
        //String name = rs.getString("name");
         userData = rs.getInt(1) + " : " + rs.getString(2);

        System.out.println(userData);

        rs.next();
        //String name = rs.getString("name");
        userData = rs.getInt(1) + " : " + rs.getString(2);

        System.out.println(userData);

            

      





















    
    