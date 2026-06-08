package com.tp.tp2_elasri_fatima_mql.controller.auth;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/LogoutServlet")
public class LogoutServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse rep) throws ServletException, IOException {
        HttpSession session = req.getSession(false);

        if(session != null){
            session.removeAttribute("idUtilisateur");
            session.removeAttribute("nomUtilisateur");
            session.removeAttribute("roleUtilisateur");

            session.invalidate();
            System.out.println("session invalidate");

            req.getRequestDispatcher("login.jsp").forward(req, rep);
        }
    }
}
