package com.logic;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/** Opens a new database connection for each request. */
final class DBUtil {
    private static final String URL = "jdbc:mysql://localhost:3306/advJava3_30";
    private static final String USER = "root";

    private DBUtil() {}

    static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL JDBC driver not found", e);
        }
        return DriverManager.getConnection(URL, USER, System.getenv("DB_PASSWORD"));
    }
}
