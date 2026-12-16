package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Provides connections to the HRIS SQLite database.
 */
public class DatabaseConnection {

    private static final String URL = "jdbc:sqlite:database/hris.db";

    public static Connection getConnection() throws SQLException {

        Connection conn = DriverManager.getConnection(URL);

        // SQLite ignores foreign keys unless this is switched on for each connection
        try (Statement stmt = conn.createStatement()) {
            stmt.execute("PRAGMA foreign_keys = ON");
        }

        return conn;
    }
}
