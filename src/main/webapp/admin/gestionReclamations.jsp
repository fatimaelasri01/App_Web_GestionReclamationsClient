<%--
  Created by IntelliJ IDEA.
  User: fatima el asri
  Date: 2026-06-06
  Time: 8:09 p.m.
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.tp.tp2_elasri_fatima_mql.model.Reclamation" %>
<%@ page import="java.util.List" %>
<html>
<head>
    <title>Gestion Reclamation</title>
</head>
<body>
    <jsp:include page="/admin/headerAdmin.jsp"/>

    <div>
        <h2>Gestion de Reclamations</h2>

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
                <th>Traite</th>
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
                    String pageTraitement = request.getContextPath()+"/admin/traiterReclamation.jsp?idReclamation="+idRec;
                %>
                <td><a href="<%= pageTraitement %>">Traiter Reclamation</a></td>
            </tr>
            <%
                }
            %>
            </tbody>
        </table>
        <%
            }
        %>
    </div>

    <jsp:include page="/admin/footerAdmin.jsp"/>
</body>
</html>
