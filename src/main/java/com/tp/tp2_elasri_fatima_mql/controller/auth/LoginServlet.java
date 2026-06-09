package com.tp.tp2_elasri_fatima_mql.controller.auth;

import com.tp.tp2_elasri_fatima_mql.model.Utilisateur;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.tp.tp2_elasri_fatima_mql.dao.UtilisateurDAO;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.Connection;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse rep) throws ServletException, IOException{
        rep.sendRedirect("login.jsp");
    }
    protected void doPost(HttpServletRequest req, HttpServletResponse rep) throws ServletException, IOException, NumberFormatException {
        String email = req.getParameter("email");
        String motDePasse = req.getParameter("motDePasse");

        Connection con = (Connection)getServletContext().getAttribute("connection");

        if (email != null && motDePasse != null){
            Utilisateur utilisateur = new Utilisateur();
            utilisateur.setEmail(email);
            utilisateur.setMotDePasse(motDePasse);
            UtilisateurDAO utilisateurDAO = new UtilisateurDAO(con);

            String auth = utilisateurDAO.authentificationUtilisateur(utilisateur);
            if(auth == null){
                req.setAttribute("messageErreur", "invalide email ou mot de passe");
                req.getRequestDispatcher("login.jsp").forward(req, rep);
            }else{
                int idUtilisateur = Integer.parseInt(auth.split(",")[0]);
                String nomUtilisateur = auth.split(",")[1];
                String roleUtilisateur = auth.split(",")[2];

                HttpSession session = req.getSession();

                session.setAttribute("idUtilisateur", idUtilisateur);
                session.setAttribute("nomUtilisateur", nomUtilisateur);
                session.setAttribute("roleUtilisateur", roleUtilisateur);

                session.setMaxInactiveInterval(60*60);

                int nbrVisiteurs = (int)getServletContext().getAttribute("nbrVisiteurs");
                nbrVisiteurs++;
                getServletContext().setAttribute("nbrVisiteurs", nbrVisiteurs);
                System.out.println("nbr visiteurs++");

                if(roleUtilisateur.equals("admin")){
                    req.getRequestDispatcher("/admin/accueilAdmin.jsp").forward(req, rep);
                }else{
                    req.getRequestDispatcher("/user/accueilClient.jsp").forward(req, rep);
                }
            }
        }
    }
}
