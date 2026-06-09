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

@WebServlet("/ModifierReclamation")
public class ModifierReclamationServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse rep) throws ServletException, IOException{
        req.getRequestDispatcher("/user/modifierReclamation.jsp").forward(req, rep);
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse rep) throws ServletException, NumberFormatException, IOException{
        int idReclamation = Integer.parseInt(req.getParameter("idReclamation"));
        String objet = req.getParameter("objet");
        String description = req.getParameter("description");

        Connection con = (Connection) getServletContext().getAttribute("connection");

        Reclamation reclamation = new Reclamation();
        reclamation.setIdReclamation(idReclamation);
        reclamation.setObjet(objet);
        reclamation.setDescription(description);

        ReclamationDAO reclamationDAO = new ReclamationDAO(con);

        boolean modifieRec = reclamationDAO.modifierReclamation(reclamation);
        if(modifieRec){
            req.getSession().setAttribute("msgSuccess", "reclamation modifiee avec success !");
            rep.sendRedirect(req.getContextPath() + "/ListeReclamations");
        }else{
            req.setAttribute("msgErreur", "Erreur lors d' enregistrement de reclamation !");
            req.getRequestDispatcher("/user/modifierReclamation.jsp").forward(req, rep);
        }
    }
}
