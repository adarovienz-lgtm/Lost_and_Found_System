/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lostandfoundsystem;

/**
 *
 * @author vienzadaro
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    // Database credentials configuration
    private static final String URL = "jdbc:mysql://localhost:3306/lost_and_found_db";
    private static final String USER = "root";
    private static final String PASSWORD = "vienzadaro123"; // ⚠️ Put your actual MySQL password here!

    public static Connection getConnection() {
        Connection connection = null;
        try {
            // Load the JDBC driver we added to the libraries earlier
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("🎉 Database Connection Successful!");
        } catch (ClassNotFoundException e) {
            System.out.println("❌ JDBC Driver not found!");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("❌ Connection failed! Check password or database status.");
            e.printStackTrace();
        }
        return connection;
    }

    // Quick test to confirm it works
    public static void main(String[] args) {
        getConnection();
    }
}