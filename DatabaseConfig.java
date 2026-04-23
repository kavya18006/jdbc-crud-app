package com.example.jdbccrud;

public class DatabaseConfig {
    private final DatabaseType type;
    private final String url;
    private final String username;
    private final String password;

    public DatabaseConfig(DatabaseType type, String url, String username, String password) {
        this.type = type;
        this.url = url;
        this.username = username;
        this.password = password;
    }

    public DatabaseType getType() {
        return type;
    }

    public String getUrl() {
        return url;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public static DatabaseConfig sampleMySql() {
        return new DatabaseConfig(
                DatabaseType.MYSQL,
                "jdbc:mysql://localhost:3306/jdbc_demo",
                "root",
                "password"
        );
    }

    public static DatabaseConfig sampleOracle() {
        return new DatabaseConfig(
                DatabaseType.ORACLE,
                "jdbc:oracle:thin:@localhost:1521:xe",
                "system",
                "password"
        );
    }
}
