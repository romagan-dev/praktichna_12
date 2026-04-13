package test.example.util;

import com.github.javafaker.Faker;
import test.example.db.DatabaseManager;
import java.sql.*;

public class DataGenerator {

    public static void generateIfEmpty() throws SQLException {
        try (Statement stmt = DatabaseManager.getConnection().createStatement()) {
            ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM students");
            rs.next();
            if (rs.getInt(1) > 0) return;
        }

        Faker faker = new Faker();
        String[] majors = {
              "Computer Science", "Mathematics", "Physics",
              "Economics", "Law", "Medicine", "Design"
        };
        String[] years = {"2020", "2021", "2022", "2023", "2024"};

        String sql =
              "INSERT INTO students(first_name,last_name,age,email,major,gpa,enrollment_year)"
                    + " VALUES(?,?,?,?,?,?,?)";

        Connection conn = DatabaseManager.getConnection();
        conn.setAutoCommit(false);
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            for (int i = 0; i < 50; i++) {
                ps.setString(1, faker.name().firstName());
                ps.setString(2, faker.name().lastName());
                ps.setInt(3, 18 + (int) (Math.random() * 8));
                ps.setString(4, faker.internet().emailAddress());
                ps.setString(5, majors[(int) (Math.random() * majors.length)]);
                ps.setDouble(6, Math.round((2.0 + Math.random() * 2.0) * 100.0) / 100.0);
                ps.setString(7, years[(int) (Math.random() * years.length)]);
                ps.addBatch();
            }
            ps.executeBatch();
            conn.commit();
        }
        conn.setAutoCommit(true);
        System.out.println("✓ Згенеровано 50 студентів");
    }
}