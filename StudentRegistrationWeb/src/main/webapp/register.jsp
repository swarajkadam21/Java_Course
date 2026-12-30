<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Student Registration</title>
</head>
<body>
    <h2>Academy Student Registration</h2>

    <%
        String error = (String) request.getAttribute("error");
        if (error != null) {
    %>
        <p style="color: red;"><%= error %></p>
    <%
        }
    %>

    <form action="students" method="post">
        Full Name: <input type="text" name="full_name"><br><br>
        Email: <input type="text" name="email"><br><br>
        Age (15-60): <input type="number" name="age"><br><br>
        Course:
        <select name="course">
            <option value="">-- Select Course --</option>
            <option value="Full Stack Java">Full Stack Java</option>
            <option value="Spring Boot">Spring Boot</option>
            <option value="Web Development">Web Development</option>
        </select><br><br>

        <input type="submit" value="Register">
    </form>

    <br>
    <a href="students">View All Students</a>
</body>
</html>