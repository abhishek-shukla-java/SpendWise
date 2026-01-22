package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class DB {

    // Database credentials
    private static final String URL = "jdbc:mysql://localhost:3306/";
    private static final String DB_NAME = "expense_tracker";
    private static final String USER = "root";        // change if needed
    private static final String PASSWORD = "NewPassword@123";    // change if needed

    public static Connection getConnection() {
        Connection con = null;

        try {
            // Load MySQL Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Step 1: Connect to MySQL server (no DB yet)
            con = DriverManager.getConnection(URL, USER, PASSWORD);
            Statement stmt = con.createStatement();

            // Step 2: Create Database if not exists
            String createDB = "CREATE DATABASE IF NOT EXISTS " + DB_NAME;
            stmt.executeUpdate(createDB);

            // Step 3: Connect to the created database
            con = DriverManager.getConnection(
                    URL + DB_NAME,
                    USER,
                    PASSWORD
            );

            stmt = con.createStatement();

            // Step 4: Create table if not exists
            String createTable =
                    "CREATE TABLE IF NOT EXISTS expenses (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY," +
                    "category VARCHAR(50)," +
                    "amount DOUBLE," +
                    "date DATE," +
                    "description VARCHAR(100)" +
                    ")";

            stmt.executeUpdate(createTable);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return con;
    }
}
