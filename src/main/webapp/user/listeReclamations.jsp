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
    <title>Reclamations</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/user/listeReclamations.css">
</head>
<body>
    <jsp:include page="/user/headerClient.jsp"/>

    <div class="reclamations">
        <h2>Liste de Reclamations</h2>

        <%
            String msgSuccess = (String) request.getAttribute("msgSuccess");
            if(msgSuccess != null){
        %>
        <p class="message"><%= msgSuccess %></p>
        <%
            }
        %>

        <%
            String msgErr = (String) request.getAttribute("msgErreur");
            if(msgErr != null){
        %>
        <p class="erreur"><%= msgErr %></p>
        <%
            }
        %>

        <a href="${pageContext.request.contextPath}/AjouterReclamation">
            <button>Ajouter Reclamation</button>
        </a>

        <%
            List<Reclamation> reclamations = (List<Reclamation>)request.getAttribute("reclamations");
            if (reclamations != null){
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
                <th>Modifier</th>
                <th>Supprimer</th>
                <th>detail</th>
            </tr>
            </thead>
            <tbody>
            <%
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
                <%
                    int idRec = reclamation.getIdReclamation();
                    String pageModification = request.getContextPath()+"/ModifierReclamation?idReclamation=" + idRec;
                %>
                <td><a href="<%= pageModification %>">modifier</a></td>
                <% String supp = request.getContextPath()+"/SupprimerReclamation?idReclamation="+idRec; %>
                <td><a href="<%= supp %>">Supprimer</a></td>
                <% String detaitsRec = request.getContextPath()+"/DetailsReclamation?idReclamation="+idRec; %>
                <td><a href="<%= detaitsRec %>">details</a></td>
            </tr>
            <%
                }
            %>
            </tbody>
        </table>
        <%
        }else{
            String msgInfo = (String)request.getAttribute("msgInfo");

        %>
        <div>
            <p><%= msgInfo %></p>
        </div>
        <%
            }
        %>
    </div>

    <jsp:include page="/user/footerClient.jsp"/>
</body>
</html>
