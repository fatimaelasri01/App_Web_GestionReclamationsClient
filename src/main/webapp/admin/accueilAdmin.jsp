<%--
  Created by IntelliJ IDEA.
  User: fatima el asri
  Date: 2026-06-06
  Time: 8:07 p.m.
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.tp.tp2_elasri_fatima_mql.model.Reclamation" %>
<%@ page import="java.util.List" %>
<%@ page import="java.sql.Connection" %>
<%@ page import="com.tp.tp2_elasri_fatima_mql.dao.ReclamationDAO" %>
<html>
<head>
    <title>Accueil Admin</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin/accueilAdmin.css">
</head>
<body>
    <jsp:include page="/admin/headerAdmin.jsp"/>

    <section id="home">
        <h2>Bienvenue <span style="color: #856404"> <%= session.getAttribute("nomUtilisateur") %> </span> sur ReclamObj</h2>

        <p>
            ReclamObj c est un module de gestion des réclamations clients permettant aux clients de déposer des réclamations
            concernant leurs commandes. Vous pouvez en tant que admin consulter les statistiques et gérer les réclamations.
        </p>
    </section>

    <section id="statistiques">
        <h2>Statistiques</h2>

        <jsp:include page="/admin/statistiques.jsp"/>
    </section>

    <section id="reclamations">
        <h2>Gestion de Reclamations</h2>

        <a href="${pageContext.request.contextPath}/GestionReclamations">
            <button>Voir toutes les réclamations -></button>
        </a>

        <%
            Connection con = (Connection) request.getServletContext().getAttribute("connection");

            ReclamationDAO reclamationDAO = new ReclamationDAO(con);
            List<Reclamation> reclamations = reclamationDAO.getReclamations();
            if(reclamations == null || reclamations.isEmpty()){
        %>
        <div>
            <p>aucune reclamation</p>
        </div>
        <%
            }else{
        %>
        <table>
            <thead>
            <tr>
                <th>ID</th>
                <th>Objet</th>
                <th>Description</th>
                <th>Date</th>
                <th>Statut</th>
                <th>Reponse</th>
                <th>Utilisateur</th>
            </tr>
            </thead>
            <tbody>
            <%
                int i = 0;
                for(Reclamation reclamation : reclamations) {
            %>
            <tr>
                <td><%= reclamation.getIdReclamation() %></td>
                <td><%= reclamation.getObjet() %></td>
                <td><%= reclamation.getDescription() %></td>
                <td><%= reclamation.getDateCreation() %></td>
                <td><%= reclamation.getStatut() %></td>
                <td><%= reclamation.getReponse() %></td>
                <td><%= reclamation.getUtilisateur().getPrenom() %> <%= reclamation.getUtilisateur().getNom() %></td>
            </tr>
            <%
                    i++;
                    if(i == 5)
                        break;
                }
            %>
            </tbody>
        </table>
        <%
            }
        %>

    </section>

    <jsp:include page="/admin/footerAdmin.jsp"/>
</body>
</html>
