package com.cabfare.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnectionManager {

    private static final String URL =
            "jdbc:mysql://localhost:3306/cab_fare_db";

    private static final String USER =
            System.getenv("DB_USER");

    private static final String PASSWORD =
            System.getenv("DB_PASSWORD");

    public static Connection getConnection() {

        Connection connection = null;

        try {

            connection = DriverManager.getConnection(
                    URL, USER, PASSWORD);

            System.out.println("Database connected successfully!");

        }
        catch (SQLException e) {

            System.out.println("Database connection failed!");
            System.out.println(e.getMessage());

        }

        return connection;
    }
}