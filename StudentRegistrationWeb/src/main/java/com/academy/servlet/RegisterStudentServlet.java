package com.academy.servlet;

import com.academy.dao.StudentDAO;
import com.academy.model.Student;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.List;

@WebServlet("/students")
public class RegisterStudentServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        StudentDAO dao = new StudentDAO();
        try {
            List<Student> list = dao.getAllStudents();
            request.setAttribute("studentList", list);
        } catch (SQLException e) {
            request.setAttribute("error", "Database Error: " + e.getMessage());
        }
        request.getRequestDispatcher("students.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String fullName = request.getParameter("full_name");
        String email = request.getParameter("email");
        String ageStr = request.getParameter("age");
        String course = request.getParameter("course");

        // 1. Validate blank fields
        if (fullName == null || fullName.trim().isEmpty() ||
            email == null || email.trim().isEmpty() ||
            ageStr == null || ageStr.trim().isEmpty() ||
            course == null || course.trim().isEmpty()) {

            request.setAttribute("error", "All fields are required!");
            request.getRequestDispatcher("register.jsp").forward(request, response);
            return;
        }

        // 2. Validate age (15 to 60)
        int age = 0;
        try {
            age = Integer.parseInt(ageStr.trim());
        } catch (NumberFormatException e) {
            request.setAttribute("error", "Age must be a number!");
            request.getRequestDispatcher("register.jsp").forward(request, response);
            return;
        }

        if (age < 15 || age > 60) {
            request.setAttribute("error", "Age must be between 15 and 60!");
            request.getRequestDispatcher("register.jsp").forward(request, response);
            return;
        }

        // 3. Insert record
        Student s = new Student(fullName.trim(), email.trim(), age, course.trim());
        StudentDAO dao = new StudentDAO();

        try {
            dao.addStudent(s);
            response.sendRedirect("students");
        } catch (SQLIntegrityConstraintViolationException e) {
            request.setAttribute("error", "Email already exists!");
            request.getRequestDispatcher("register.jsp").forward(request, response);
        } catch (SQLException e) {
            request.setAttribute("error", "Database Error: " + e.getMessage());
            request.getRequestDispatcher("register.jsp").forward(request, response);
        }
    }
}