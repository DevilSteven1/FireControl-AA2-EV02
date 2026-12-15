package com.firecontrol.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class DatabaseConnection {
    private static final String DEFAULT_URL = "jdbc:mariadb://localhost:3306/firecontrol_db";
    private DatabaseConnection() { }

    public static Connection getConnection() throws SQLException {
        String url = System.getenv().getOrDefault("FIRECONTROL_DB_URL", DEFAULT_URL);
        String user = System.getenv().getOrDefault("FIRECONTROL_DB_USER", "root");
        String password = System.getenv().getOrDefault("FIRECONTROL_DB_PASSWORD", "");
        return DriverManager.getConnection(url, user, password);
    }
}
