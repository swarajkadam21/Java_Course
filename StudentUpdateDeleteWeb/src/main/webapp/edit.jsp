<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.academy.model.Student" %>
<!DOCTYPE html>
<html>
<head>
    <title>Edit Student</title>
</head>
<body>
    <h2>Edit Student Details</h2>

    <%
        String error = (String) request.getAttribute("error");
        if (error != null) {
    %>
        <p style="color: red;"><%= error %></p>
    <%
        }
        Student s = (Student) request.getAttribute("student");
        if (s != null) {
    %>

    <form action="<%= request.getContextPath() %>/student/update" method="post">
        <input type="hidden" name="student_id" value="<%= s.getStudentId() %>">

        Full Name: <input type="text" name="full_name" value="<%= s.getFullName() != null ? s.getFullName() : "" %>"><br><br>
        Email: <input type="text" name="email" value="<%= s.getEmail() != null ? s.getEmail() : "" %>"><br><br>
        Age (15-60): <input type="number" name="age" value="<%= s.getAge() %>"><br><br>
        Course:
        <select name="course">
            <option value="Full Stack Java" <%= "Full Stack Java".equals(s.getCourse()) ? "selected" : "" %>>Full Stack Java</option>
            <option value="Spring Boot" <%= "Spring Boot".equals(s.getCourse()) ? "selected" : "" %>>Spring Boot</option>
            <option value="Web Development" <%= "Web Development".equals(s.getCourse()) ? "selected" : "" %>>Web Development</option>
        </select><br><br>

        <input type="submit" value="Update Student">
        <a href="<%= request.getContextPath() %>/students">Cancel</a>
    </form>

    <%
        }
    %>
</body>
</html>