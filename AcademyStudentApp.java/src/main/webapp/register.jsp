
<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <title>Student Registration</title>

    <style>
        body {
            font-family: Arial;
            background-color: #f2f2f2;
        }

        .container {
            width: 400px;
            margin: 50px auto;
            background: white;
            padding: 25px;
            border-radius: 10px;
            box-shadow: 0 0 10px #ccc;
        }

        h2 {
            text-align: center;
            color: #333;
        }

        label {
            display: block;
            margin-top: 12px;
        }

        input, select {
            width: 100%;
            padding: 10px;
            margin-top: 5px;
            box-sizing: border-box;
        }

        button {
            width: 100%;
            padding: 12px;
            margin-top: 20px;
            background: #007bff;
            color: white;
            border: none;
            cursor: pointer;
        }

        .error {
            color: red;
            text-align: center;
        }
    </style>
</head>

<body>

<div class="container">

    <h2>Academy Student Registration</h2>

    <% if (request.getAttribute("error") != null) { %>
        <p class="error">
            <%= request.getAttribute("error") %>
        </p>
    <% } %>

    <form action="${pageContext.request.contextPath}/register"
          method="post">

        <label>Full Name:</label>
        <input type="text"
               name="full_name"
               placeholder="Enter full name"
               required>

        <label>Email:</label>
        <input type="email"
               name="email"
               placeholder="Enter email"
               required>

        <label>Age:</label>
        <input type="number"
               name="age"
               min="16"
               max="100"
               placeholder="Enter age"
               required>

        <label>Course:</label>
        <select name="course" required>
            <option value="">Select Course</option>
            <option value="Java">Java</option>
            <option value="Python">Python</option>
            <option value="Web Development">Web Development</option>
            <option value="Database Management">Database Management</option>
        </select>

        <button type="submit">Register Student</button>

    </form>

    <p style="text-align:center;">
        <a href="index.jsp">Back to Home</a>
    </p>

</div>

</body>
</html>
