<%--
  Created by IntelliJ IDEA.
  User: fatima el asri
  Date: 2026-06-06
  Time: 8:08 p.m.
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Ajout Reclamation</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/user/nouvelleReclamation.css">
</head>
<body>
    <jsp:include page="/user/headerClient.jsp"/>

    <div>
        <h2>Nouvelle Reclamation</h2>
        <div class="form">
            <form action="${pageContext.request.contextPath}/AjouterReclamation"
                  method="post">

                <label for="objet">Objet :</label>
                <input type="text" id="objet" name="objet" required>
                <label for="description">Description :</label>
                <textarea id="description" name="description" rows="6" cols="30" required></textarea>

                <input type="submit" value="Envoyer la réclamation">
            </form>
        </div>

        <%
            String msgErr = (String) request.getAttribute("msgErreur");
            if(msgErr != null){
        %>
        <p class="message"><%= msgErr %></p>
        <%
            }
        %>

    </div>

    <jsp:include page="/user/footerClient.jsp"/>
</body>
</html>
