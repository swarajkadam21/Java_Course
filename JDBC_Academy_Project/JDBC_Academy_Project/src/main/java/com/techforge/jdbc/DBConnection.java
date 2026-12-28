package com.techforge.jdbc;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL =
            "jdbc:mysql://localhost:3307/vehicle_db";

    private static final String USER = "root";

    // Enter your MySQL password here
    private static final String PASSWORD = "Swaraj21";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
