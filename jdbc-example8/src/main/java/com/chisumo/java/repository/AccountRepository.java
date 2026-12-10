package com.chisumo.java.repository;

import com.chisumo.java.domain.Account;

import java.sql.*;

//will give have the methods to interact with the database

//(ORM) - Hibernate ,JPA.md
//Object Relational Mapping (ORM)
//Account (domain object) <----------> table 'account'
//obj <--------------> record
public class AccountRepository {

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    private Connection getConnection(){

        String url = "jdbc:mysql://localhost:3306/DemoDB";
        String username = "root";
        String password = "admin123";
        try {
            return DriverManager.getConnection(url, username, password);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public Account getAccountById(int id) throws Exception {
        Connection con = null;

        try {
            con = getConnection();
            PreparedStatement ps = con.prepareStatement("SELECT * FROM account WHERE id = ?");
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if(rs.next()){
                Account account = new Account();
                account.setId(rs.getInt("id"));
                account.setName(rs.getString("name"));
                account.setBalance(rs.getDouble("balance"));
                return account;
            }
        }finally {
            if(con != null){
                con.close();
            }
        }

        return null;
    }

    public void saveAccount(Account account) throws  Exception{

        Connection con = null;

        try {
            con = getConnection();
            PreparedStatement ps = null;
            if (account.getId() == null){
                ps = con.prepareStatement("INSERT INTO account (name, balance) VALUES (?, ?)");
                ps.setString(1, account.getName());
                ps.setDouble(2, account.getBalance());

                ps.executeUpdate();
            }else{
                ps = con.prepareStatement("UPDATE account SET  name=?, balance=? WHERE id=?");
                ps.setString(1, account.getName());
                ps.setDouble(2, account.getBalance());
                ps.setInt(3, account.getId());

                ps.executeUpdate();
            }
        }finally {
            if(con != null){
                con.close();
            }
        }
    }
}
