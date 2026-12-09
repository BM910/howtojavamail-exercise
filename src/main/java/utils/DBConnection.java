package utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("Error loading the database driver.", e);
        }
        return DriverManager.getConnection(
                env("DB_URL", "jdbc:postgresql://localhost:5432/howtojdbc"),
                env("DB_USER", "postgres"),
                env("DB_PASSWORD", "123456"));
    }

    private static String env(String name, String defaultValue) {
        String value = System.getenv(name);
        return value != null ? value : defaultValue;
    }
}