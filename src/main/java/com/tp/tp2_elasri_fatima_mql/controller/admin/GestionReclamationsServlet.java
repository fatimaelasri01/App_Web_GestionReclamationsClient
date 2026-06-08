package com.tp.tp2_elasri_fatima_mql.controller.admin;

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

@WebServlet("/GestionReclamations")
public class GestionReclamationsServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse rep) throws ServletException, IOException {

        Connection con = (Connection) getServletContext().getAttribute("connection");

        ReclamationDAO reclamationDAO = new ReclamationDAO(con);

        List<Reclamation> reclamations = reclamationDAO.getReclamations();
        if(reclamations.isEmpty()){
            req.setAttribute("isRec", false);
            req.setAttribute("msgInfo", "aucunne reclamation declaree");
        }else{
            req.setAttribute("isRec", true);
            req.setAttribute("reclamations", reclamations);
        }
        req.getRequestDispatcher("gestionReclamations.jsp").forward(req, rep);
    }
}
