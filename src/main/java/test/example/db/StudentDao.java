package test.example.db;

import test.example.model.Student;
import java.sql.*;
import java.util.*;

public class StudentDao {

    public List<Student> findAll() throws SQLException {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT * FROM students";
        try (Statement stmt = DatabaseManager.getConnection().createStatement();
              ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) list.add(map(rs));
        }
        return list;
    }

    public List<Student> search(String query) throws SQLException {
        List<Student> list = new ArrayList<>();
        String sql =
              """
              SELECT * FROM students
              WHERE LOWER(first_name) LIKE ? OR LOWER(last_name) LIKE ?
                 OR LOWER(email) LIKE ? OR LOWER(major) LIKE ?
              """;
        try (PreparedStatement ps = DatabaseManager.getConnection().prepareStatement(sql)) {
            String q = "%" + query.toLowerCase() + "%";
            ps.setString(1, q);
            ps.setString(2, q);
            ps.setString(3, q);
            ps.setString(4, q);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(map(rs));
        }
        return list;
    }

    public void insert(Student s) throws SQLException {
        String sql =
              "INSERT INTO students(first_name,last_name,age,email,major,gpa,enrollment_year)"
                    + " VALUES(?,?,?,?,?,?,?)";
        try (PreparedStatement ps = DatabaseManager.getConnection().prepareStatement(sql)) {
            ps.setString(1, s.getFirstName());
            ps.setString(2, s.getLastName());
            ps.setInt(3, s.getAge());
            ps.setString(4, s.getEmail());
            ps.setString(5, s.getMajor());
            ps.setDouble(6, s.getGpa());
            ps.setString(7, s.getEnrollmentYear());
            ps.executeUpdate();
        }
    }

    public void update(Student s) throws SQLException {
        String sql =
              "UPDATE students SET first_name=?,last_name=?,age=?,email=?,major=?,gpa=?,"
                    + "enrollment_year=? WHERE id=?";
        try (PreparedStatement ps = DatabaseManager.getConnection().prepareStatement(sql)) {
            ps.setString(1, s.getFirstName());
            ps.setString(2, s.getLastName());
            ps.setInt(3, s.getAge());
            ps.setString(4, s.getEmail());
            ps.setString(5, s.getMajor());
            ps.setDouble(6, s.getGpa());
            ps.setString(7, s.getEnrollmentYear());
            ps.setInt(8, s.getId());
            ps.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM students WHERE id=?";
        try (PreparedStatement ps = DatabaseManager.getConnection().prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    private Student map(ResultSet rs) throws SQLException {
        return new Student(
              rs.getInt("id"),
              rs.getString("first_name"),
              rs.getString("last_name"),
              rs.getInt("age"),
              rs.getString("email"),
              rs.getString("major"),
              rs.getDouble("gpa"),
              rs.getString("enrollment_year"));
    }
}