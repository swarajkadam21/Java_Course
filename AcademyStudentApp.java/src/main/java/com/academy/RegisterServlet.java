
package com.academy;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private StudentDAO dao = new StudentDAO();

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        // Read form values
        String name = request.getParameter("full_name");
        String email = request.getParameter("email");
        String ageText = request.getParameter("age");
        String course = request.getParameter("course");

        // Check empty values
        if (name == null || name.trim().isEmpty() ||
            email == null || email.trim().isEmpty() ||
            ageText == null || ageText.trim().isEmpty() ||
            course == null || course.trim().isEmpty()) {

            request.setAttribute("error",
                    "All fields are required.");

            request.getRequestDispatcher("register.jsp")
                   .forward(request, response);
            return;
        }

        name = name.trim();
        email = email.trim();
        course = course.trim();

        // Validate email
        if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {

            request.setAttribute("error",
                    "Please enter a valid email address.");

            request.getRequestDispatcher("register.jsp")
                   .forward(request, response);
            return;
        }

        // Validate age
        int age;

        try {
            age = Integer.parseInt(ageText.trim());

        } catch (NumberFormatException e) {

            request.setAttribute("error",
                    "Age must be a valid number.");

            request.getRequestDispatcher("register.jsp")
                   .forward(request, response);
            return;
        }

        if (age < 16 || age > 100) {

            request.setAttribute("error",
                    "Age must be between 16 and 100.");

            request.getRequestDispatcher("register.jsp")
                   .forward(request, response);
            return;
        }

        // Insert student using DAO
        boolean result = dao.addStudent(name, email, age, course);

        if (result) {

            // Registration successful
            response.sendRedirect(
                    request.getContextPath() + "/students");

        } else {

            request.setAttribute("error",
                    "Unable to register student. Check database connection or duplicate email.");

            request.getRequestDispatcher("register.jsp")
                   .forward(request, response);
        }
    }
}
