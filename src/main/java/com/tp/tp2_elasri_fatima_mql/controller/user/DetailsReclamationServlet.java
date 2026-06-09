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

@WebServlet("/DetailsReclamation")
public class DetailsReclamationServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse rep) throws ServletException, IOException {
        int idReclamation = Integer.parseInt(req.getParameter("idReclamation"));
        Connection con = (Connection) getServletContext().getAttribute("connection");

        ReclamationDAO reclamationDAO = new ReclamationDAO(con);

        Reclamation reclamation = reclamationDAO.getReclamationParID(idReclamation);
        if(reclamation == null){
            req.getSession().setAttribute("msgErreur", "Erreur lors de recuperation de detail de reclamation!");
            rep.sendRedirect(req.getContextPath() + "/ListeReclamations");
        }else{
            req.setAttribute("reclamation", reclamation);
        }
        req.getRequestDispatcher("/user/detailsReclamation.jsp").forward(req, rep);
    }
}
