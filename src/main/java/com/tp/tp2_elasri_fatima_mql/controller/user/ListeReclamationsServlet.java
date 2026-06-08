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
        int idUtilisateur = (int) req.getSession(false).getAttribute("idUtilisateur");

        Connection con = (Connection) getServletContext().getAttribute("connection");

        ReclamationDAO reclamationDAO = new ReclamationDAO(con);

        List<Reclamation> reclamations = reclamationDAO.getReclamationParClient(idUtilisateur);
        if(reclamations.isEmpty()){
            req.setAttribute("msgInfo", "aucunne reclamation declaree");
        }else{
            req.setAttribute("reclamations", reclamations);
        }
        req.getRequestDispatcher("listeReclamation.jsp").forward(req, rep);
    }
}
