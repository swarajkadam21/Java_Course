
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="java.util.Map" %>

<!DOCTYPE html>
<html>
<head>
    <title>Student Directory</title>

    <style>
        body {
            font-family: Arial;
            background: #f2f2f2;
            padding: 30px;
        }

        .container {
            width: 90%;
            margin: auto;
            background: white;
            padding: 25px;
            border-radius: 10px;
        }

        h2 {
            text-align: center;
        }

        .search-box {
            margin: 20px 0;
            text-align: center;
        }

        input {
            padding: 10px;
            width: 250px;
        }

        button {
            padding: 10px 20px;
            background: #007bff;
            color: white;
            border: none;
            cursor: pointer;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 20px;
        }

        th, td {
            border: 1px solid #ddd;
            padding: 12px;
            text-align: center;
        }

        th {
            background: #007bff;
            color: white;
        }

        tr:nth-child(even) {
            background: #f2f2f2;
        }

        .no-data {
            text-align: center;
            color: red;
        }
    </style>
</head>

<body>

<div class="container">

    <h2>Academy Student Directory</h2>

    <!-- Search Form -->
    <div class="search-box">

        <form action="${pageContext.request.contextPath}/students"
              method="get">

            <input type="text"
                   name="keyword"
                   placeholder="Search by name or course"
                   value="<%= request.getAttribute("keyword") == null ? "" : request.getAttribute("keyword") %>">

            <button type="submit">Search</button>

            <a href="${pageContext.request.contextPath}/students">
                Show All
            </a>

        </form>

    </div>

    <!-- Student Table -->

    <table>

        <tr>
            <th>Student ID</th>
            <th>Full Name</th>
            <th>Email</th>
            <th>Age</th>
            <th>Course</th>
        </tr>

        <%
            List<Map<String, Object>> students =
                (List<Map<String, Object>>) request.getAttribute("students");

            if (students != null && !students.isEmpty()) {

                for (Map<String, Object> student : students) {
        %>

        <tr>
            <td><%= student.get("student_id") %></td>
            <td><%= student.get("full_name") %></td>
            <td><%= student.get("email") %></td>
            <td><%= student.get("age") %></td>
            <td><%= student.get("course") %></td>
        </tr>

        <%
                }

            } else {
        %>

        <tr>
            <td colspan="5" class="no-data">
                No students found.
            </td>
        </tr>

        <%
            }
        %>

    </table>

    <br>

    <a href="index.jsp">Back to Home</a>

    &nbsp; | &nbsp;

    <a href="register.jsp">Register New Student</a>

</div>

</body>
</html>
