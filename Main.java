package com.example.jdbccrud;

import java.sql.Connection;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
        DatabaseConfig config = DatabaseConfig.sampleMySql();
        // To use Oracle instead, change the line above to:
        // DatabaseConfig config = DatabaseConfig.sampleOracle();

        try (Connection connection = ConnectionFactory.getConnection(config)) {
            StudentDao studentDao = new StudentDao(connection, config.getType());

            System.out.println("Connected to database successfully.");

            studentDao.createTable();
            System.out.println("Table created successfully.");

            studentDao.insertStudent(new Student(1, "Alice", "alice@example.com"));
            studentDao.insertStudent(new Student(2, "Bob", "bob@example.com"));
            System.out.println("Inserted sample records.");

            System.out.println("\nAll students:");
            studentDao.getAllStudents();

            studentDao.updateStudentEmail(1, "alice.new@example.com");
            System.out.println("\nUpdated Alice's email.");

            System.out.println("\nStudents after update:");
            studentDao.getAllStudents();

            studentDao.deleteStudent(2);
            System.out.println("\nDeleted Bob.");

            System.out.println("\nStudents after delete:");
            studentDao.getAllStudents();
        } catch (SQLException e) {
            System.err.println("Database error: " + e.getMessage());
        } catch (IllegalStateException e) {
            System.err.println("Configuration error: " + e.getMessage());
        }
    }
}
