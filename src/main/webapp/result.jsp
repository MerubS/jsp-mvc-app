<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Your Results</title>
</head>
<body>
    <h1>Hello, ${name}!</h1>

    <p><strong>Message:</strong> ${message}</p>

    <table border="1" cellpadding="10">
        <tr>
            <th>Name</th>
            <td>${name}</td>
        </tr>
        <tr>
            <th>Favorite Food</th>
            <td>${food}</td>
        </tr>
        <tr>
            <th>Age</th>
            <td>${age}</td>
        </tr>
        <tr>
            <th>Category</th>
            <td>${category}</td>
        </tr>
    </table>

    <br>
    <a href="${pageContext.request.contextPath}/index.jsp">← Go Back</a>
</body>
</html>