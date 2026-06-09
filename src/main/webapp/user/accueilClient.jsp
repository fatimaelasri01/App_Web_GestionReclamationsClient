<%--
  Created by IntelliJ IDEA.
  User: fatima el asri
  Date: 2026-06-06
  Time: 8:06 p.m.
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.sql.Connection" %>
<%@ page import="com.tp.tp2_elasri_fatima_mql.dao.ReclamationDAO" %>
<%@ page import="com.tp.tp2_elasri_fatima_mql.model.Reclamation" %>
<%@ page import="java.util.List" %>
<html>
<head>
    <title>Accueil Client</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/user/accueilClient.css">
</head>
<body>
    <jsp:include page="/user/headerClient.jsp"/>

    <section id="home">
        <h2>Bienvenue <span style="color: #856404"> <%= session.getAttribute("nomUtilisateur") %> </span> sur ReclamObj</h2>

        <p>
            ReclamObj c est un module de gestion des réclamations clients permettant aux clients de déposer des réclamations
            concernant leurs commandes.
        </p>
    </section>

    <section id="reclamations">
        <h2>Gestion de Reclamations</h2>

        <a href="${pageContext.request.contextPath}/ListeReclamations">
            <button>Voir toutes les réclamations -></button>
        </a>

        <%
            Connection con = (Connection) request.getServletContext().getAttribute("connection");

            ReclamationDAO reclamationDAO = new ReclamationDAO(con);
            int idUtilisateur = (int)session.getAttribute("idUtilisateur");
            List<Reclamation> reclamations = reclamationDAO.getReclamationParClient(idUtilisateur);
            if(reclamations.isEmpty()){
        %>
        <div>
            <p>aucune reclamation</p>
        </div>
        <%
        }else{
        %>
        <br><br><p>Nombre totale de Reclamation : <span style="color: #856404"><%= reclamations.size() %></span></p>
        <table>
            <thead>
            <tr>
                <th>ID</th>
                <th>Objet</th>
                <th>Description</th>
                <th>Date</th>
                <th>Statut</th>
                <th>Reponse</th>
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
                <td></td>
            </tr>
            <%
                    i++;
                    if(i == 3)
                        break;
                }
            %>
            </tbody>
        </table>
        <%
            }
        %>

    </section>

    <jsp:include page="/user/footerClient.jsp"/>
</body>
</html>
