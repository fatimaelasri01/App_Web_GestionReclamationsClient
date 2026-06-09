package com.tp.tp2_elasri_fatima_mql.listener;

import jakarta.servlet.annotation.WebListener;
import jakarta.servlet.http.HttpSessionEvent;
import jakarta.servlet.http.HttpSessionListener;

@WebListener
public class SessionListener implements HttpSessionListener {

    @Override
    public void sessionCreated(HttpSessionEvent se) {
        int nbrSessionActive = (int)se.getSession().getServletContext().getAttribute("nbrSessionActive");
        nbrSessionActive++;
        se.getSession().getServletContext().setAttribute("nbrSessionActive", nbrSessionActive);
        System.out.println("client connecter++");
    }

    @Override
    public void sessionDestroyed(HttpSessionEvent se){
        int nbrSessionActive = (int)se.getSession().getServletContext().getAttribute("nbrSessionActive");
        nbrSessionActive--;
        se.getSession().getServletContext().setAttribute("nbrSessionActive", nbrSessionActive);
        System.out.println("client connecter--");
    }
}
