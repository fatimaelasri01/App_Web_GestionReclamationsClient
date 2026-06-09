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

@WebServlet("/TraitementReclamation")
public class TraitementReclamationServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse rep) throws ServletException, IOException {
        req.getRequestDispatcher("admin/traiterReclamation.jsp").forward(req, rep);
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse rep) throws ServletException, NumberFormatException, IOException {
        int idReclamation = Integer.parseInt(req.getParameter("idReclamation"));
        String statut = req.getParameter("statut");
        String reponse = req.getParameter("reponse");

        Connection con = (Connection) getServletContext().getAttribute("connection");

        ReclamationDAO reclamationDAO = new ReclamationDAO(con);

        boolean modifieStatut = reclamationDAO.modifierStatutReclamation(idReclamation, statut);
        boolean enregistreRep = reclamationDAO.enregistrerReponse(idReclamation, reponse);
        if(modifieStatut && enregistreRep){
            System.out.println("reclamation traitee avec success !");
            req.getSession().setAttribute("msgSuccess", "reclamation traitee avec success !");
            //req.setAttribute("msgSuccess", "reclamation traitee avec success !");
            //req.getRequestDispatcher("/admin/gestionReclamations.jsp").forward(req, rep);
        }else{
            System.out.println("Erreur lors de traitement de reclamation !");
            req.getSession().setAttribute("msgErreur", "Erreur lors de traitement de reclamation  !");
            //req.setAttribute("msgErreur", "Erreur lors de traitement de reclamation !");
            //req.getRequestDispatcher("/admin/gestionReclamations.jsp").forward(req, rep);
        }
        rep.sendRedirect(req.getContextPath() + "/GestionReclamations");
    }
}
