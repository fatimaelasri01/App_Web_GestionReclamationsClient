<%--
  Created by IntelliJ IDEA.
  User: fatima el asri
  Date: 2026-06-06
  Time: 8:09 p.m.
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.tp.tp2_elasri_fatima_mql.model.Reclamation" %>
<%@ page import="com.tp.tp2_elasri_fatima_mql.dao.ReclamationDAO" %>
<%@ page import="java.sql.Connection" %>
<html>
<head>
    <title>Traitement de Reclamation</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin/traiterReclamation.css">
</head>
<body>
    <jsp:include page="/admin/headerAdmin.jsp"/>

    <%
        Connection con = (Connection) request.getServletContext().getAttribute("connection");
        ReclamationDAO reclamationDAO = new ReclamationDAO(con);
        int idRec = Integer.parseInt(request.getParameter("idReclamation"));
        Reclamation reclamation = reclamationDAO.getReclamationParID(idRec);
    %>

    <h2>Traitement d'une Reclamation</h2>

    <form class="form" action="${pageContext.request.contextPath}/TraitementReclamation" method="post">

        <label for="idRec">ID Réclamation :</label>
        <input type="text" id="idRec" value="<%= reclamation.getIdReclamation() %>" readonly>
        <input type="hidden" name="idReclamation" value="<%= reclamation.getIdReclamation() %>"><br><br>

        <label for="objet">Objet :</label>
        <input type="text" id="objet" value="<%= reclamation.getObjet() %>" readonly><br><br>

        <label for="description">Description :</label>
        <textarea id="description" rows="6" cols="20" readonly><%= reclamation.getDescription() %></textarea><br><br>

        <label for="dateCreation">Date création :</label>
        <input type="text" id="dateCreation" value="<%= reclamation.getDateCreation() %>" readonly><br><br>

        <label for="statut">Statut :</label>
        <select id="statut" name="statut">
            <option value="En Attente" <%= "En Attente".equals(reclamation.getStatut()) ? "selected" : "" %>>
                En attente
            </option>
            <option value="En Cours" <%= "En Cours".equals(reclamation.getStatut()) ? "selected" : "" %>>
                En cours
            </option>
            <option value="Traitee"<%= "Traitee".equals(reclamation.getStatut()) ? "selected" : "" %>>
                Traitee
            </option>
        </select><br><br>

        <label for="reponse">Réponse :</label>
        <textarea id="reponse" name="reponse" rows="6" cols="50">
            <%= reclamation.getReponse() == null ? "" : reclamation.getReponse() %>
        </textarea><br><br>
        <input type="Submit" value="Enregistrer"/>
    </form>

    <jsp:include page="/admin/footerAdmin.jsp"/>
</body>
</html>
