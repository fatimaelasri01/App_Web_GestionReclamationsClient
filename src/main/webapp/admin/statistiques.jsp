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
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin/statistiques.css">
</head>
<div>
    <%
        Connection con = (Connection) request.getServletContext().getAttribute("connection");

        ReclamationDAO reclamationDAO = new ReclamationDAO(con);
        int totalRec = reclamationDAO.totalReclamations() != null ? reclamationDAO.totalReclamations() : -1;
        int RecAttente = reclamationDAO.nombreReclamationsParStatut("En Attente") != null ? reclamationDAO.nombreReclamationsParStatut("En Attente") : -1;
        int RecEnCours = reclamationDAO.nombreReclamationsParStatut("En Cours") != null ? reclamationDAO.nombreReclamationsParStatut("En Cours") : -1;
        int RecTraitee = reclamationDAO.nombreReclamationsParStatut("Traitee") != null ? reclamationDAO.nombreReclamationsParStatut("Traitee") : -1;

        UtilisateurDAO utilisateurDAO = new UtilisateurDAO(con);
        int totalClient = utilisateurDAO.totalClient() != null ? utilisateurDAO.totalClient() : -1;
    %>

    <p>Total Reclamation : <%= totalRec!=-1 ? totalRec : "Erreur" %></p>
    <p>Total Reclamation En Attente : <%= RecAttente!=-1 ? RecAttente : "Erreur" %></p>
    <p>Total Reclamation En Cours : <%= RecEnCours!=-1 ? RecEnCours : "Erreur" %></p>
    <p>Total Reclamation Traitee : <%= RecTraitee!=-1 ? RecTraitee : "Erreur" %></p>
    <p>Total Client : <%= totalClient!=-1 ? totalClient : "Erreur" %></p>

    <% if(session.getServletContext().getAttribute("nbrSessionActive") != null){
        int nbrSessionActive = (int)session.getServletContext().getAttribute("nbrSessionActive");
    %>
    <p>
        nombre de client connecte : <%= nbrSessionActive %>
    </p>
    <%}%>

    <% if(session.getServletContext().getAttribute("nbrVisiteurs") != null){
        int nbrVisiteurs = (int)session.getServletContext().getAttribute("nbrVisiteurs");
    %>
    <p>
        nombre totale de visiteurs : <%= nbrVisiteurs %>
    </p>
    <%}%>

</div>
