<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Track a Githuber</title>
</head>
<body>
    <h1>Track a Githuber</h1>

    <form action="${pageContext.request.contextPath}/track" method="post">
        <label for="login">GitHub login:</label>
        <input type="text" id="login" name="login" required>
        <button type="submit">Track</button>
    </form>

    <p>
        <a href="${pageContext.request.contextPath}/githubers">Back to list</a>
    </p>
</body>
</html>