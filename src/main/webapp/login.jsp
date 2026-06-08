<%--
  Created by IntelliJ IDEA.
  User: fatima el asri
  Date: 2026-06-08
  Time: 2:57 a.m.
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Login</title>
    <link rel="stylesheet" href="login.css">
</head>
<body>
    <form action="${pageContext.request.contextPath}/LoginServlet" method="POST">
        <h1>Bienvenu dans ReclamObj</h1>
        <div>
            <label for="email">Email :</label>
            <input type="email" name="email" id="email" placeholder="user@gmail.com" required /><br><br>
            <label for="motDePasse">Mot de passe :</label>
            <input type="password" name="motDePasse" id="motDePasse" required /><br><br>
            <input type="submit" value="Se connecter" />
        </div>
    </form>
</body>
</html>
