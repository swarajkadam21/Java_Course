
package com.academy;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/students")
public class StudentListServlet extends HttpServlet {

    private StudentDAO dao = new StudentDAO();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        // Get search keyword
        String keyword = request.getParameter("keyword");

        List<Map<String, Object>> students;

        // Display all students or search students
        if (keyword == null || keyword.trim().isEmpty()) {

            students = dao.getAllStudents();

        } else {

            students = dao.searchStudents(keyword.trim());
        }

        // Send student records to JSP
        request.setAttribute("students", students);
        request.setAttribute("keyword", keyword);

        // Open students.jsp
        request.getRequestDispatcher("students.jsp")
               .forward(request, response);
    }
}
