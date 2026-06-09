package com.tp.tp2_elasri_fatima_mql.controller.user;

import com.tp.tp2_elasri_fatima_mql.dao.ReclamationDAO;
import com.tp.tp2_elasri_fatima_mql.model.Reclamation;
import com.tp.tp2_elasri_fatima_mql.model.Utilisateur;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Connection;

@WebServlet("/AjouterReclamation")
public class AjouterReclamationServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse rep) throws ServletException, IOException, NullPointerException {
        req.getRequestDispatcher("/user/nouvelleReclamation.jsp").forward(req, rep);
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse rep) throws ServletException, IOException {
        String objet = req.getParameter("objet");
        String description = req.getParameter("description");

        if(req.getSession(false) != null && req.getSession(false).getAttribute("idUtilisateur") != null){
            int idUtilisateur = (int) req.getSession(false).getAttribute("idUtilisateur");

            Connection con = (Connection) getServletContext().getAttribute("connection");

            Utilisateur utilisateur = new Utilisateur();
            utilisateur.setIdUtilisateur(idUtilisateur);

            Reclamation reclamation = new Reclamation();
            reclamation.setObjet(objet);
            reclamation.setDescription(description);
            reclamation.setUtilisateur(utilisateur);

            ReclamationDAO reclamationDAO = new ReclamationDAO(con);

            boolean ajoutRec = reclamationDAO.ajouterReclamation(reclamation);
            if(ajoutRec){
                req.getSession().setAttribute("msgSuccess", "reclamation ajoutee avec success !");
                rep.sendRedirect(req.getContextPath() + "/ListeReclamations");
            } else {
                req.setAttribute("msgErreur", "Erreur lors de l'enregistrement !");
                req.getRequestDispatcher("/user/nouvelleReclamation.jsp").forward(req, rep);
            }
        }
    }

}
