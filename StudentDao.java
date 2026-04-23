package com.example.jdbccrud;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class StudentDao {
    private final Connection connection;
    private final DatabaseType databaseType;

    public StudentDao(Connection connection, DatabaseType databaseType) {
        this.connection = connection;
        this.databaseType = databaseType;
    }

    public void createTable() throws SQLException {
        if (tableExists("STUDENTS")) {
            return;
        }

        String sql;
        if (databaseType == DatabaseType.ORACLE) {
            sql = """
                    CREATE TABLE students (
                        id NUMBER PRIMARY KEY,
                        name VARCHAR2(100) NOT NULL,
                        email VARCHAR2(100) NOT NULL
                    )
                    """;
        } else {
            sql = """
                    CREATE TABLE students (
                        id INT PRIMARY KEY,
                        name VARCHAR(100) NOT NULL,
                        email VARCHAR(100) NOT NULL
                    )
                    """;
        }

        try (Statement statement = connection.createStatement()) {
            statement.execute(sql);
        }
    }

    private boolean tableExists(String tableName) throws SQLException {
        DatabaseMetaData metaData = connection.getMetaData();
        try (ResultSet rs = metaData.getTables(null, null, tableName, null)) {
            return rs.next();
        }
    }

    public void insertStudent(Student student) throws SQLException {
        String sql = "INSERT INTO students (id, name, email) VALUES (?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, student.getId());
            ps.setString(2, student.getName());
            ps.setString(3, student.getEmail());
            ps.executeUpdate();
        }
    }

    public void getAllStudents() throws SQLException {
        String sql = "SELECT id, name, email FROM students";
        try (Statement statement = connection.createStatement();
             ResultSet rs = statement.executeQuery(sql)) {
            while (rs.next()) {
                Student student = new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email")
                );
                System.out.println(student);
            }
        }
    }

    public void updateStudentEmail(int id, String newEmail) throws SQLException {
        String sql = "UPDATE students SET email = ? WHERE id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, newEmail);
            ps.setInt(2, id);
            ps.executeUpdate();
        }
    }

    public void deleteStudent(int id) throws SQLException {
        String sql = "DELETE FROM students WHERE id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}
