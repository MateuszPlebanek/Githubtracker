<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Githubers</title>
</head>
<body>
    <h1>Githubers list</h1>

    <p>
        <a href="${pageContext.request.contextPath}/track">Track a new Githuber</a>
    </p>

    <ul>
        <c:forEach var="githuber" items="${githubers}">
            <li>${githuber.login}</li>
        </c:forEach>
    </ul>
</body>
</html>