package src.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Simple DB connection utility. By default it uses SQLite for phase-2 ease-of-use.
 *
 * If you want MySQL, change URL, USER and PASSWORD accordingly and add the MySQL JDBC driver
 * dependency to your project.
 */
public class DBConnection {
    // Default: SQLite file-based DB inside project folder
    private static final String URL = "jdbc:sqlite:bank.db";

    // Example MySQL config (commented):
    // private static final String URL = "jdbc:mysql://localhost:3306/bankdb?useSSL=false&serverTimezone=UTC";
    // private static final String USER = "root";
    // private static final String PASSWORD = "your_password_here";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL);
    }
}
