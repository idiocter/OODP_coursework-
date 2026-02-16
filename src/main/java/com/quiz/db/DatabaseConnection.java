package com.quiz.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.stream.Collectors;

/**
 * Singleton class for managing database connections.
 * <p>
 * This class implements the Singleton design pattern to ensure only one
 * database connection is maintained throughout the application lifecycle.
 * It handles connection initialization, reconnection, and database schema
 * setup through SQL initialization scripts.
 * </p>
 *
 * <h3>Design Patterns:</h3>
 * <ul>
 *   <li><b>Singleton</b> - Ensures single connection instance</li>
 *   <li><b>Lazy Initialization</b> - Connection created on first request</li>
 * </ul>
 *
 * <h3>Database Configuration:</h3>
 * <p>
 * Currently configured for MySQL database. The connection URL includes
 * the createDatabaseIfNotExist parameter to automatically create the
 * database on first run.
 * </p>
 *
 * @author Quiz Application Team
 * @version 1.0
 */
public class DatabaseConnection {

    /** Singleton connection instance */
    private static Connection connection;

    /** Database connection URL with auto-create database option */
    private static final String URL = "jdbc:mysql://localhost:3306/quiz_db?createDatabaseIfNotExist=true";

    /** Database username */
    private static final String USER = "root";

    /** Database password */
    private static final String PASSWORD = "RootPassword123!";

    /**
     * Private constructor to prevent external instantiation.
     * <p>
     * Enforces the Singleton pattern by making the constructor private.
     * </p>
     */
    private DatabaseConnection() {}

    /**
     * Gets the singleton database connection instance.
     * <p>
     * Creates a new connection if one doesn't exist or if the existing
     * connection has been closed. On first connection, initializes the
     * database schema by running the db_init.sql script.
     * </p>
     *
     * @return The active database Connection
     * @throws RuntimeException if the JDBC driver is not found or connection fails
     */
    public static Connection getConnection() {
        try {
            // Check if connection needs to be created or reopened
            if (connection == null || connection.isClosed()) {
                // Load MySQL JDBC driver
                Class.forName("com.mysql.cj.jdbc.Driver");

                // Establish connection
                connection = DriverManager.getConnection(URL, USER, PASSWORD);

                // Initialize database schema on first connection
                initializeDatabase();
            }
        } catch (ClassNotFoundException e) {
            System.err.println("[ERROR] MySQL JDBC Driver not found. Please ensure mysql-connector-j is in the classpath.");
            throw new RuntimeException("Database driver not found", e);
        } catch (SQLException e) {
            System.err.println("[ERROR] Failed to connect to MySQL database at " + URL);
            System.err.println("[ERROR] Check if MySQL server is running and credentials are correct.");
            throw new RuntimeException("Database connection failed", e);
        }
        return connection;
    }

    /**
     * Initializes the database schema from SQL script.
     * <p>
     * Reads the db_init.sql resource file and executes all SQL commands
     * to set up the required tables and initial data. Commands in the
     * file are separated by semicolons.
     * </p>
     */
    private static void initializeDatabase() {
        try (var inputStream = DatabaseConnection.class.getResourceAsStream("/db_init.sql")) {
            // Check if initialization script exists
            if (inputStream == null) {
                System.err.println("Could not find db_init.sql");
                return;
            }

            // Read entire SQL file content
            String sql = new BufferedReader(new InputStreamReader(inputStream))
                    .lines().collect(Collectors.joining("\n"));

            // Split into individual commands and execute each
            String[] commands = sql.split(";");
            try (Statement statement = connection.createStatement()) {
                for (String command : commands) {
                    if (!command.trim().isEmpty()) {
                        statement.execute(command);
                    }
                }
            }
        } catch (IOException | SQLException e) {
            e.printStackTrace();
        }
    }
}
