<%--
  Created by IntelliJ IDEA.
  User: fatima el asri
  Date: 2026-06-08
  Time: 11:45 a.m.
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<head>
    <title>Acceuil Admin</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/header.css">
</head>
<header>
    <div class="logo">
        <h1>ReclamObj</h1>
    </div>

    <nav>
        <ul>
            <li><a href="#home">Accueil</a></li>
            <li><a href="#statistiques">Statistiques</a></li>
            <li><a href="#reclamations">Gestion Réclamations</a></li>
        </ul>
    </nav>

    <div class="deconnecter">
        <form action="${pageContext.request.contextPath}/LogoutServlet" method="post">
            <input type="submit" value="deconnecter"/>
        </form>
    </div>

</header>
