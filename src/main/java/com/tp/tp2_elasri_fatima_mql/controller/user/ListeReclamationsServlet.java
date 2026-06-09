package com.tp.tp2_elasri_fatima_mql.controller.user;

import com.tp.tp2_elasri_fatima_mql.dao.ReclamationDAO;
import com.tp.tp2_elasri_fatima_mql.model.Reclamation;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Connection;
import java.util.List;

@WebServlet("/ListeReclamations")
public class ListeReclamationsServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse rep) throws ServletException, IOException {

        String msgSuccess = (String) req.getSession().getAttribute("msgSuccess");
        if(msgSuccess != null) {
            req.setAttribute("msgSuccess", msgSuccess);
            req.getSession().removeAttribute("msgSuccess"); // important : nettoyer après
        }

        String msgErreur = (String) req.getSession().getAttribute("msgErreur");
        if(msgErreur != null) {
            req.setAttribute("msgErreur", msgSuccess);
            req.getSession().removeAttribute("msgErreur"); // important : nettoyer après
        }

        int idUtilisateur = (int) req.getSession(false).getAttribute("idUtilisateur");

        Connection con = (Connection) getServletContext().getAttribute("connection");

        ReclamationDAO reclamationDAO = new ReclamationDAO(con);

        List<Reclamation> reclamations = reclamationDAO.getReclamationParClient(idUtilisateur);
        if(reclamations.isEmpty()){
            System.out.printf("aucunne reclamation declaree");
            req.setAttribute("msgInfo", "aucunne reclamation declaree");
        }else{
            System.out.printf("liste reclamation");
            req.setAttribute("reclamations", reclamations);
        }
        req.getRequestDispatcher("/user/listeReclamations.jsp").forward(req, rep);
    }
}
