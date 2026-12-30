<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.academy.model.Student" %>
<!DOCTYPE html>
<html>
<head>
    <title>Manage Students</title>
</head>
<body>
    <h2>Academy Students — Update & Delete</h2>

    <%
        String msg = request.getParameter("msg");
        if (msg != null) {
    %>
        <p style="color: blue;"><b><%= msg %></b></p>
    <%
        }
    %>

    <table border="1" cellpadding="8">
        <tr>
            <th>ID</th>
            <th>Full Name</th>
            <th>Email</th>
            <th>Age</th>
            <th>Course</th>
            <th>Actions</th>
        </tr>

        <%
            List<Student> list = (List<Student>) request.getAttribute("studentList");
            if (list != null && !list.isEmpty()) {
                for (Student s : list) {
        %>
        <tr>
            <td><%= s.getStudentId() %></td>
            <td><%= s.getFullName() %></td>
            <td><%= s.getEmail() %></td>
            <td><%= s.getAge() %></td>
            <td><%= s.getCourse() %></td>
            <td>
                <a href="<%= request.getContextPath() %>/student/edit?id=<%= s.getStudentId() %>">Edit</a>
                |
                <form action="<%= request.getContextPath() %>/student/delete" method="post" style="display:inline;"
                      onsubmit="return confirm('Delete this student?');">
                    <input type="hidden" name="student_id" value="<%= s.getStudentId() %>">
                    <input type="submit" value="Delete">
                </form>
            </td>
        </tr>
        <%
                }
            } else {
        %>
        <tr>
            <td colspan="6">No students found.</td>
        </tr>
        <%
            }
        %>
    </table>
</body>
</html>