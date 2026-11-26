package com.chisumogeek.java;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;
import java.math.BigDecimal;

public class App {

    // Database configuration
    private static final String URL =
            "jdbc:mysql://localhost:3306/DemoDB?useSSL=false&serverTimezone=UTC";

    private static final String USERNAME = "root";
    private static final String PASSWORD = "admin123";

    public static void main(String[] args) {

        // Load JDBC driver
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver not found!");
            e.printStackTrace();
            return;
        }

        // Establish database connection
        try (Connection con = DriverManager.getConnection(URL, USERNAME, PASSWORD);
             Scanner scanner = new Scanner(System.in)) {

            System.out.println("================================");
            System.out.println("   JDBC CRUD APPLICATION");
            System.out.println("================================");

            int choice;

            do {

                // Display menu
                System.out.println("\n1. Create Account");
                System.out.println("2. Read Accounts");
                System.out.println("3. Update Account");
                System.out.println("4. Delete Account");
                System.out.println("5. Exit");

                System.out.print("\nEnter your choice: ");

                choice = Integer.parseInt(scanner.nextLine());

                try {

                    switch (choice) {

                        case 1:
                            createAccount(con, scanner);
                            break;

                        case 2:
                            readAccounts(con);
                            break;

                        case 3:
                            updateAccount(con, scanner);
                            break;

                        case 4:
                            deleteAccount(con, scanner);
                            break;

                        case 5:
                            System.out.println("Exiting application...");
                            break;

                        default:
                            System.out.println("Invalid choice!");
                    }

                } catch (SQLException e) {
                    System.out.println("Database operation failed!");
                    System.out.println(e.getMessage());

                } catch (NumberFormatException e) {
                    System.out.println("Invalid input! Enter a valid number.");
                }

            } while (choice != 5);

        } catch (SQLException e) {
            System.out.println("Database connection failed!");
            e.printStackTrace();
        }
    }

    // ==========================================
    // CREATE - INSERT ACCOUNT
    // ==========================================

    public static void createAccount(
            Connection con, Scanner scanner) throws SQLException {

        System.out.println("\n--- CREATE ACCOUNT ---");

        System.out.print("Enter account ID: ");
        int id = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter account name: ");
        String name = scanner.nextLine();

        System.out.print("Enter account balance: ");
        BigDecimal balance = new BigDecimal(scanner.nextLine());

        String query =
                "INSERT INTO account (id, name, balance) VALUES (?, ?, ?)";

        //stop attacks
        try (PreparedStatement stmt = con.prepareStatement(query)) {

            stmt.setInt(1, id);
            stmt.setString(2, name);
            stmt.setBigDecimal(3, balance);

            int rowsInserted = stmt.executeUpdate();

            if (rowsInserted > 0) {
                System.out.println("Account created successfully!");
            }
        }
    }

    // ==========================================
    // READ - SELECT ALL ACCOUNTS
    // ==========================================

    public static void readAccounts(Connection con) throws SQLException {

        System.out.println("\n--- ACCOUNT RECORDS ---");

        String query = "SELECT * FROM account";

        try (PreparedStatement stmt = con.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            boolean found = false;

            System.out.println("---------------------------------------------");
            System.out.printf("%-10s %-20s %-15s%n",
                    "ID", "NAME", "BALANCE");
            System.out.println("---------------------------------------------");

            while (rs.next()) {

                found = true;

                int id = rs.getInt("id");
                String name = rs.getString("name");
                BigDecimal balance = rs.getBigDecimal("balance");

                System.out.printf("%-10d %-20s %-15s%n",
                        id, name, balance);
            }

            if (!found) {
                System.out.println("No accounts found!");
            }

            System.out.println("---------------------------------------------");
        }
    }

    // ==========================================
    // UPDATE - MODIFY ACCOUNT
    // ==========================================

    public static void updateAccount(
            Connection con, Scanner scanner) throws SQLException {

        System.out.println("\n--- UPDATE ACCOUNT ---");

        System.out.print("Enter account ID to update: ");
        int id = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter new account name: ");
        String name = scanner.nextLine();

        System.out.print("Enter new account balance: ");
        BigDecimal balance = new BigDecimal(scanner.nextLine());

        String query =
                "UPDATE account SET name = ?, balance = ? WHERE id = ?";

        try (PreparedStatement stmt = con.prepareStatement(query)) {

            stmt.setString(1, name);
            stmt.setBigDecimal(2, balance);
            stmt.setInt(3, id);

            int rowsUpdated = stmt.executeUpdate();

            if (rowsUpdated > 0) {
                System.out.println("Account updated successfully!");
            } else {
                System.out.println("Account ID not found!");
            }
        }
    }

    // ==========================================
    // DELETE - REMOVE ACCOUNT
    // ==========================================

    public static void deleteAccount(
            Connection con, Scanner scanner) throws SQLException {

        System.out.println("\n--- DELETE ACCOUNT ---");

        System.out.print("Enter account ID to delete: ");
        int id = Integer.parseInt(scanner.nextLine());

        String query = "DELETE FROM account WHERE id = ?";

        try (PreparedStatement stmt = con.prepareStatement(query)) {

            stmt.setInt(1, id);

            int rowsDeleted = stmt.executeUpdate();

            if (rowsDeleted > 0) {
                System.out.println("Account deleted successfully!");
            } else {
                System.out.println("Account ID not found!");
            }
        }
    }
}




//PreparedStatement stmt = con.prepareStatement(query);//PrepareStatement
//stmt.setInt(1, id);
//stmt.setString(2, name);
//stmt.setDouble(3, 10000.00);