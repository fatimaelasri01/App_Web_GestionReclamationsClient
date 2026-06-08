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
<html>
<head>
    <title>Accueil Admin</title>
</head>
<body>
    <jsp:include page="/admin/headerAdmin.jsp"/>

    <section id="home">
        <h2>Bienvenue <%= session.getAttribute("nomUtilisateur") %> sur ReclamObj</h2>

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
        <h2>Gestion Reclamations</h2>

        <a href="${pageContext.request.contextPath}/admin/gestionReclamations.jsp">
            <button>Voir toutes les réclamations -></button>
        </a>

        <%
            boolean isRec = (boolean) request.getAttribute("Rec");
            if (!isRec){
        %>
        <div>
            <p><%= request.getAttribute("msgInfo")%></p>
        </div>
        <%
            }else{
                List<Reclamation> reclamations = (List<Reclamation>)request.getAttribute("reclamations");
        %>
        <table border="1">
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
                for(Reclamation reclamation : reclamations) {
            %>
            <tr>
                <td><%= reclamation.getIdReclamation() %>></td>
            </tr>
            <%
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
