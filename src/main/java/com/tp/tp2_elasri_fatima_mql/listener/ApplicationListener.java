package com.tp.tp2_elasri_fatima_mql.listener;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

@WebListener
public class ApplicationListener implements ServletContextListener {
    @Override
    public void contextInitialized(ServletContextEvent sce) {
        try {
            System.out.println("demarrage d application");
            Class.forName("com.mysql.cj.jdbc.Driver");
            try {
                Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/ecommerce_reclamations", "root", "");
                sce.getServletContext().setAttribute("connection", connection);
                System.out.println("connection BD success");
                int nbrVisiteurs = 0;
                int nbrSessionActive = 0;
                sce.getServletContext().setAttribute("nbrVisiteurs", nbrVisiteurs);
                sce.getServletContext().setAttribute("nbrSessionActive", nbrSessionActive);
            }catch (SQLException se) {
                    System.err.println("erreur lors de la connection a la base de donnee" + se.getMessage());
            }
        } catch (ClassNotFoundException e) {
            System.err.println("erreur lors du chargement de la classe driver" + e.getMessage());
        }
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce){
        try{
            Connection con = (Connection)sce.getServletContext().getAttribute("connection");
            if(con != null)
                con.close();
            System.out.println("application arretee");
        }catch(SQLException se){
            System.err.println("erreur lors de fermeture de connection BD" + se.getMessage());
        }
    }
}