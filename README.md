# JDBC CRUD App

This is a basic Java standalone application that connects to a database using JDBC and performs CRUD operations on a `students` table.

## Technologies

- Java 17
- JDBC
- Maven
- MySQL or Oracle

## Project Structure

- `Main.java` - runs the demo
- `ConnectionFactory.java` - creates JDBC connection
- `DatabaseConfig.java` - keeps database configuration
- `Student.java` - model class
- `StudentDao.java` - CRUD operations

## Database Setup

Use either MySQL or Oracle.

### MySQL example

Create a database named `jdbc_demo`, then update username and password in `DatabaseConfig.sampleMySql()`.

### Oracle example

Update username and password in `DatabaseConfig.sampleOracle()`.

## Run

```bash
mvn compile
mvn exec:java
```

## Switch Database

In `Main.java`:

```java
DatabaseConfig config = DatabaseConfig.sampleMySql();
```

or:

```java
DatabaseConfig config = DatabaseConfig.sampleOracle();
```
