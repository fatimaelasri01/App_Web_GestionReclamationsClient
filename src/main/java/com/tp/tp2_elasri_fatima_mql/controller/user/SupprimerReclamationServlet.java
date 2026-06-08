package com.tp.tp2_elasri_fatima_mql.controller.user;

import com.tp.tp2_elasri_fatima_mql.dao.ReclamationDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Connection;

@WebServlet("/SupprimerReclamation")
public class SupprimerReclamationServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse rep) throws ServletException, NumberFormatException, IOException {
        int idReclamation = Integer.parseInt(req.getParameter("idReclamation"));

        Connection con = (Connection) getServletContext().getAttribute("connection");

        ReclamationDAO reclamationDAO = new ReclamationDAO(con);

        boolean suppRec = reclamationDAO.supprimerReclamation(idReclamation);
        if(suppRec){
            req.setAttribute("msgSuccess", "reclamation ajoutee avec success !");
        }else{
            req.setAttribute("msgErreur", "Erreur lors d' enregistrement de reclamation !");
        }
        //req.getRequestDispatcher("listeReclamation.jsp").forward(req, rep);
    }
}
