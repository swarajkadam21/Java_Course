
package com.academy;

import java.sql.*;
import java.util.*;

public class StudentDAO {

    // Add new student
    public boolean addStudent(String name, String email,
                              int age, String course) {

        String sql = "INSERT INTO students "
                   + "(full_name, email, age, course) "
                   + "VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setInt(3, age);
            ps.setString(4, course);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Display all students
    public List<Map<String, Object>> getAllStudents() {

        List<Map<String, Object>> students = new ArrayList<>();

        String sql = "SELECT * FROM students ORDER BY student_id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Map<String, Object> student = new HashMap<>();

                student.put("student_id", rs.getInt("student_id"));
                student.put("full_name", rs.getString("full_name"));
                student.put("email", rs.getString("email"));
                student.put("age", rs.getInt("age"));
                student.put("course", rs.getString("course"));

                students.add(student);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return students;
    }

    // Search students by name or course
    public List<Map<String, Object>> searchStudents(String keyword) {

        List<Map<String, Object>> students = new ArrayList<>();

        String sql = "SELECT * FROM students "
                   + "WHERE full_name LIKE ? OR course LIKE ? "
                   + "ORDER BY student_id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Map<String, Object> student = new HashMap<>();

                    student.put("student_id", rs.getInt("student_id"));
                    student.put("full_name", rs.getString("full_name"));
                    student.put("email", rs.getString("email"));
                    student.put("age", rs.getInt("age"));
                    student.put("course", rs.getString("course"));

                    students.add(student);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return students;
    }
}
