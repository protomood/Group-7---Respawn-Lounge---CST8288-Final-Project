package com.respawn.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Manages JDBC connections to the MySQL 8.0.40 database.
 */
public class DBConnection {
    private static final String URL = "jdbc:mysql://localhost:3307/respawn_lounge?useSSL=false&allowPublicKeyRetrieval=true";
    private static final String USER = "cst8288";
    private static final String PASSWORD = "cst8288";

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL JDBC Driver not found.", e);
        }
    }
}
