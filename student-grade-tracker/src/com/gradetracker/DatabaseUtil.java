package com.gradetracker;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DatabaseUtil {
    private static final String DB_URL = "jdbc:sqlite:students.db";

    static {
        try {
            Class.forName("org.sqlite.JDBC");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("SQLite JDBC driver not found.", e);
        }
    }

    public static void createTableIfNotExists() {
        String sql = "CREATE TABLE IF NOT EXISTS students (" +
                     "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                     "name TEXT NOT NULL," +
                     "grade REAL NOT NULL)";
        try (Connection conn = DriverManager.getConnection(DB_URL);
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            throw new RuntimeException("Failed to create table: " + e.getMessage(), e);
        }
    }

    public static void insertStudent(Student student) {
        String sql = "INSERT INTO students (name, grade) VALUES (?, ?)";
        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, student.getName());
            ps.setFloat(2, student.getGrade());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Failed to insert student: " + e.getMessage(), e);
        }
    }

    public static List<Student> getAllStudents() {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT name, grade FROM students ORDER BY id";
        try (Connection conn = DriverManager.getConnection(DB_URL);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Student(rs.getString("name"), rs.getFloat("grade")));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to retrieve students: " + e.getMessage(), e);
        }
        return list;
    }

    public static boolean deleteByName(String name) {
        String sql = "DELETE FROM students WHERE id = (" +
                     "SELECT id FROM students WHERE LOWER(name) = LOWER(?) LIMIT 1)";
        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, name);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Failed to delete student: " + e.getMessage(), e);
        }
    }

    public static List<Student> searchByName(String query) {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT name, grade FROM students WHERE LOWER(name) LIKE LOWER(?) ORDER BY id";
        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + query + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Student(rs.getString("name"), rs.getFloat("grade")));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to search students: " + e.getMessage(), e);
        }
        return list;
    }
}
