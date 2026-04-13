package test.example.db;

import java.sql.*;

public class DatabaseManager {

    private static final String URL = "jdbc:h2:./students_db;DB_CLOSE_DELAY=-1";
    private static Connection connection;

    public static Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            connection = DriverManager.getConnection(URL, "sa", "");
        }
        return connection;
    }

    public static void createTable() throws SQLException {
        String sql =
              """
              CREATE TABLE IF NOT EXISTS students (
                  id INT AUTO_INCREMENT PRIMARY KEY,
                  first_name VARCHAR(50),
                  last_name  VARCHAR(50),
                  age        INT,
                  email      VARCHAR(100),
                  major      VARCHAR(100),
                  gpa        DOUBLE,
                  enrollment_year VARCHAR(10)
              )
              """;
        try (Statement stmt = getConnection().createStatement()) {
            stmt.execute(sql);
        }
    }
}