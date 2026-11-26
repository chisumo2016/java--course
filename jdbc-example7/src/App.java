

import org.apache.commons.dbcp2.BasicDataSource;

import java.sql.*;

/**
 * POOL
 */
public class App
{
    public static void main( String[] args ) throws Exception
    {
        BasicDataSource dataSource = new BasicDataSource();
        dataSource.setDriverClassName("com.mysql.cj.jdbc.Driver");
        dataSource.setUrl("jdbc:mysql://localhost:3306/DemoDB?useSSL=false");
        dataSource.setUsername("root");
        dataSource.setPassword("admin123");
        dataSource.setMaxTotal(10);
        dataSource.setMaxIdle(2);
        dataSource.setValidationQuery("SELECT 1");


        Connection con = dataSource.getConnection();

        Statement stmt = con.createStatement();

        ResultSet rs = stmt.executeQuery("SELECT * FROM account");

        while (rs.next())
        {
            int id = rs.getInt(1);
            String name = rs.getString(2);
            double balance =  rs.getDouble(3);

            System.out.printf("id :%d, name :%s, balance :%f %n", id, name, balance);
        }

        con.close();
    }
}
