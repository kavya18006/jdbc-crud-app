package com.example.jdbccrud;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {

    public static Connection getConnection(DatabaseConfig config) throws SQLException {
        loadDriver(config.getType());
        return DriverManager.getConnection(
                config.getUrl(),
                config.getUsername(),
                config.getPassword()
        );
    }

    private static void loadDriver(DatabaseType type) {
        try {
            if (type == DatabaseType.MYSQL) {
                Class.forName("com.mysql.cj.jdbc.Driver");
            } else {
                Class.forName("oracle.jdbc.OracleDriver");
            }
        } catch (ClassNotFoundException e) {
            throw new IllegalStateException("JDBC driver not found for " + type, e);
        }
    }
}
