/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sudoku;

/**
 *
 * @author TANISHA SAHU
 */
import java.sql.*;

public class DBConnection {

    // Database URL, username, and password
    private static final String DB_URL = "jdbc:mysql://localhost:3306/sudoku";
    private static final String DB_USERNAME = "root";  // Your MySQL username
    private static final String DB_PASSWORD = "akash";  // Your MySQL password

    // Method to establish the connection
    public static Connection getConnection() throws SQLException {
        try {
            // Registering the JDBC driver (not necessary in modern versions of JDBC)
            // Class.forName("com.mysql.cj.jdbc.Driver");

            // Establish and return a connection to the MySQL database
            return DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD);
        } catch (SQLException e) {
            throw new SQLException("Error while connecting to the database", e);
        }
    }

    // Method to insert a new user


public static boolean insertUser(String fullName, String email, String password) {
    String sql = "INSERT INTO users (full_name, email, password) VALUES (?, ?, ?)";
    try (Connection conn = getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setString(1, fullName);
        stmt.setString(2, email);
        stmt.setString(3, password);

        int rowsAffected = stmt.executeUpdate();
        return rowsAffected > 0;
    } catch (SQLException e) {
        System.out.println("Error inserting user: " + e.getMessage());
        return false;
    }
}

public static boolean authenticateUser(String email, String password) {
    String sql = "SELECT password FROM users WHERE email = ?";
    try (Connection conn = getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setString(1, email);
        ResultSet rs = stmt.executeQuery();

        if (rs.next()) {
            // Get the stored password
            String storedPassword = rs.getString("password");

            // Compare the stored password with the input password
            return storedPassword.equals(password);
        }
    } catch (SQLException e) {
        System.out.println("Error during authentication: " + e.getMessage());
    }
    return false;
}
public static boolean saveUserScore(String email, int score) {
    String sql = "INSERT INTO user_scores (email, score) VALUES (?, ?)";
    try (Connection conn = getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setString(1, email);
        stmt.setInt(2, score);

        int rowsAffected = stmt.executeUpdate();
        return rowsAffected > 0;
    } catch (SQLException e) {
        System.out.println("Error saving user score: " + e.getMessage());
        return false;
    }
}
public static boolean updateUserScore(String email, int score) {
    String sql = "UPDATE users SET score = ? WHERE email = ?";
    try (Connection conn = getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setInt(1, score); // Pass the dynamic score
        stmt.setString(2, email);

        int rowsUpdated = stmt.executeUpdate();
        return rowsUpdated > 0;
    } catch (SQLException e) {
        System.out.println("Error updating user score: " + e.getMessage());
    }
    return false;
}

public static int getUserScore(String email) {
    String sql = "SELECT score FROM users WHERE email = ?";
    try (Connection conn = getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setString(1, email);
        ResultSet rs = stmt.executeQuery();

        if (rs.next()) {
            return rs.getInt("score");
        }
    } catch (SQLException e) {
        System.out.println("Error retrieving user score: " + e.getMessage());
    }
    return 0; // Return 0 if no score is found or an error occurs
}

}


