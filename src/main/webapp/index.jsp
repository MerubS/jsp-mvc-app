<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>User Info Form</title>
</head>
<body>
    <h1>Tell Us About You</h1>

    <form action="${pageContext.request.contextPath}/process" method="post">

        <label>Name:</label><br>
        <input type="text" name="name" required /><br><br>

        <label>Favorite Food:</label><br>
        <input type="text" name="food" required /><br><br>

        <label>Age:</label><br>
        <input type="number" name="age" required /><br><br>

        <button type="submit">Submit</button>
    </form>
</body>
</html>