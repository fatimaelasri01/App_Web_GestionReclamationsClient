<%@ page import="com.tp.tp2_elasri_fatima_mql.model.Reclamation" %>
<%@ page import="com.tp.tp2_elasri_fatima_mql.dao.ReclamationDAO" %>
<%@ page import="java.sql.Connection" %><%--
  Created by IntelliJ IDEA.
  User: fatima el asri
  Date: 2026-06-06
  Time: 8:08 p.m.
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Modifier Reclamation</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/user/modifierReclamation.css">
</head>
<body>
    <%
        Connection con = (Connection) request.getServletContext().getAttribute("connection");
        ReclamationDAO reclamationDAO = new ReclamationDAO(con);
        int idRec = Integer.parseInt(request.getParameter("idReclamation"));
        Reclamation reclamation = reclamationDAO.getReclamationParID(idRec);
    %>
    <jsp:include page="/user/headerClient.jsp"/>

    <h2>Modification d'une Reclamation</h2>

    <form class="form" action="${pageContext.request.contextPath}/ModifierReclamation" method="post">

        <label for="idRec">ID Réclamation :</label>
        <input type="text" id="idRec" value="<%= reclamation.getIdReclamation() %>" readonly>
        <input type="hidden" name="idReclamation" value="<%= reclamation.getIdReclamation() %>"><br><br>

        <label for="objet">Objet :</label>
        <input type="text" name="objet" id="objet" value="<%= reclamation.getObjet() %>" required><br><br>

        <label for="description">Description :</label>
        <textarea name="description" id="description" rows="6" cols="30" required><%= reclamation.getDescription() %></textarea><br><br>

        <label for="dateCreation">Date création :</label>
        <input type="text" id="dateCreation" value="<%= reclamation.getDateCreation() %>" readonly><br><br>

        <label for="statut">Statut :</label>
        <input type="text" id="statut" value="<%= reclamation.getStatut() %>" readonly><br><br>

        <label for="reponse">Réponse :</label>
        <textarea id="reponse" name="reponse" rows="6" cols="50" readonly>
                <%= reclamation.getReponse() == null ? "" : reclamation.getReponse() %>
            </textarea><br><br>
        <input type="Submit" value="Enregistrer"/>
    </form>

    <jsp:include page="/user/footerClient.jsp"/>
</body>
</html>
