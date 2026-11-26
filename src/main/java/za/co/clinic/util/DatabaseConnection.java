package za.co.clinic.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/** Central JDBC connection helper for the clinic database. */
public final class DatabaseConnection {
    private static final String URL =
            System.getenv().getOrDefault("CLINIC_DB_URL",
                    "jdbc:mysql://localhost:3306/clinic_appointments?useSSL=false&serverTimezone=UTC");
    private static final String USER =
            System.getenv().getOrDefault("CLINIC_DB_USER", "root");
    private static final String PASSWORD =
            System.getenv().getOrDefault("CLINIC_DB_PASSWORD", "");

    private DatabaseConnection() { }

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException ex) {
            throw new SQLException("MySQL JDBC driver not found", ex);
        } catch (SQLException ex) {
            System.err.println("Database connection failed: " + ex.getMessage());
            throw ex;
        }
    }
}
