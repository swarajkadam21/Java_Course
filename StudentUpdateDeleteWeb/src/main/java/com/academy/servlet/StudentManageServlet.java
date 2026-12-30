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

@WebServlet({"/students", "/student/edit", "/student/update", "/student/delete"})
public class StudentManageServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String path = request.getServletPath();
        StudentDAO dao = new StudentDAO();

        if ("/student/edit".equals(path)) {
            String idStr = request.getParameter("id");
            int id = 0;
            try {
                id = Integer.parseInt(idStr);
            } catch (Exception e) {
                response.sendRedirect(request.getContextPath() + "/students?msg=Invalid+student+ID");
                return;
            }

            try {
                Student s = dao.getStudentById(id);
                if (s == null) {
                    response.sendRedirect(request.getContextPath() + "/students?msg=Student+not+found+for+ID+" + id);
                    return;
                }
                request.setAttribute("student", s);
                request.getRequestDispatcher("/edit.jsp").forward(request, response);
            } catch (SQLException e) {
                response.sendRedirect(request.getContextPath() + "/students?msg=Database+error");
            }
        } else {
            try {
                List<Student> list = dao.getAllStudents();
                request.setAttribute("studentList", list);
            } catch (SQLException e) {
                request.setAttribute("error", "Database Error: " + e.getMessage());
            }
            request.getRequestDispatcher("/students.jsp").forward(request, response);
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String path = request.getServletPath();
        StudentDAO dao = new StudentDAO();

        if ("/student/update".equals(path)) {
            String idStr = request.getParameter("student_id");
            String fullName = request.getParameter("full_name");
            String email = request.getParameter("email");
            String ageStr = request.getParameter("age");
            String course = request.getParameter("course");

            int id = 0;
            try {
                id = Integer.parseInt(idStr);
            } catch (Exception e) {
                response.sendRedirect(request.getContextPath() + "/students?msg=Invalid+student+ID");
                return;
            }

            // Validate blank fields
            if (fullName == null || fullName.trim().isEmpty() ||
                email == null || email.trim().isEmpty() ||
                ageStr == null || ageStr.trim().isEmpty() ||
                course == null || course.trim().isEmpty()) {

                request.setAttribute("error", "All fields are required!");
                request.setAttribute("student", new Student(id, fullName, email, 0, course));
                request.getRequestDispatcher("/edit.jsp").forward(request, response);
                return;
            }

            // Validate age (15 to 60)
            int age = 0;
            try {
                age = Integer.parseInt(ageStr.trim());
            } catch (NumberFormatException e) {
                request.setAttribute("error", "Age must be a number!");
                request.setAttribute("student", new Student(id, fullName, email, 0, course));
                request.getRequestDispatcher("/edit.jsp").forward(request, response);
                return;
            }

            if (age < 15 || age > 60) {
                request.setAttribute("error", "Age must be between 15 and 60!");
                request.setAttribute("student", new Student(id, fullName, email, age, course));
                request.getRequestDispatcher("/edit.jsp").forward(request, response);
                return;
            }

            Student s = new Student(id, fullName.trim(), email.trim(), age, course.trim());

            try {
                boolean updated = dao.updateStudent(s);
                if (updated) {
                    response.sendRedirect(request.getContextPath() + "/students?msg=Student+updated+successfully");
                } else {
                    response.sendRedirect(request.getContextPath() + "/students?msg=Student+ID+not+found");
                }
            } catch (SQLIntegrityConstraintViolationException e) {
                request.setAttribute("error", "Email already exists! Please use a different email.");
                request.setAttribute("student", s);
                request.getRequestDispatcher("/edit.jsp").forward(request, response);
            } catch (SQLException e) {
                request.setAttribute("error", "Database Error: " + e.getMessage());
                request.setAttribute("student", s);
                request.getRequestDispatcher("/edit.jsp").forward(request, response);
            }

        } else if ("/student/delete".equals(path)) {
            String idStr = request.getParameter("student_id");
            int id = 0;
            try {
                id = Integer.parseInt(idStr);
            } catch (Exception e) {
                response.sendRedirect(request.getContextPath() + "/students?msg=Invalid+student+ID");
                return;
            }

            try {
                boolean deleted = dao.deleteStudent(id);
                if (deleted) {
                    response.sendRedirect(request.getContextPath() + "/students?msg=Student+deleted+successfully");
                } else {
                    response.sendRedirect(request.getContextPath() + "/students?msg=Student+ID+not+found");
                }
            } catch (SQLException e) {
                response.sendRedirect(request.getContextPath() + "/students?msg=Error+deleting+student");
            }
        }
    }
}