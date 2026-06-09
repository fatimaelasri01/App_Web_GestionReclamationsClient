<%@ page import="java.sql.Connection" %>
<%@ page import="com.tp.tp2_elasri_fatima_mql.dao.ReclamationDAO" %>
<%@ page import="com.tp.tp2_elasri_fatima_mql.dao.UtilisateurDAO" %><%--
  Created by IntelliJ IDEA.
  User: fatima el asri
  Date: 2026-06-06
  Time: 8:11 p.m.
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<head>
    <title>Acceuil Admin</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/statistiques.css">
</head>
<div>
    <%
        Connection con = (Connection) request.getServletContext().getAttribute("connection");

        ReclamationDAO reclamationDAO = new ReclamationDAO(con);
        int totalRec = reclamationDAO.totalReclamations();
        int RecAttente = reclamationDAO.nombreReclamationsParStatut("En Attente");
        int RecEnCours = reclamationDAO.nombreReclamationsParStatut("En Cours");
        int RecTraitee = reclamationDAO.nombreReclamationsParStatut("Traitee");

        UtilisateurDAO utilisateurDAO = new UtilisateurDAO(con);
        int totalClient = utilisateurDAO.totalClient();
    %>

    <p>Total Reclamation : <%= totalRec %></p>
    <p>Total Reclamation En Attente : <%= RecAttente %></p>
    <p>Total Reclamation En Cours : <%= RecEnCours %></p>
    <p>Total Reclamation Traitee : <%= RecTraitee %></p>
    <p>Total Client : <%= totalClient %></p>
</div>
