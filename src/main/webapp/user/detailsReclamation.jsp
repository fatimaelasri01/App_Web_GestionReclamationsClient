<%@ page import="com.tp.tp2_elasri_fatima_mql.model.Reclamation" %><%--
  Created by IntelliJ IDEA.
  User: fatima el asri
  Date: 2026-06-06
  Time: 8:08 p.m.
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Details Reclamation</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/user/detailsReclamation.css">
</head>
<body>
<jsp:include page="/user/headerClient.jsp"/>

<div class="reclamations">
    <h2>Detail de Reclamation</h2>


    <%
        Reclamation reclamation = (Reclamation)request.getAttribute("reclamation");
        if (reclamation != null){
    %>
    <table>
        <thead>
        <tr>
            <th>Objet</th>
            <th>Description</th>
            <th>Statut</th>
            <th>Reponse</th>
        </tr>
        </thead>
        <tbody>
        <tr>
            <td><%= reclamation.getObjet() %></td>
            <td><%= reclamation.getDescription() %></td>
            <td><%= reclamation.getStatut() %></td>
            <td><%= reclamation.getReponse() %></td>
        </tr>
        </tbody>
    </table>
    <%
        }
    %>
</div>

<jsp:include page="/user/footerClient.jsp"/>
</body>
</html>
