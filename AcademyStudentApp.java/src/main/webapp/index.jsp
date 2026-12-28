
<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <title>Academy Student Application</title>
</head>
<body>

    <h1>Academy Student Management System</h1>

    <h3>Welcome to Academy</h3>

    <a href="register.jsp">
        Register New Student
    </a>

    <br><br>

    <a href="${pageContext.request.contextPath}/students">
        View Student Directory
    </a>

</body>
</html>
