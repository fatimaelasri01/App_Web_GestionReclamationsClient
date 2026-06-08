package com.tp.tp2_elasri_fatima_mql.listener;

import jakarta.servlet.annotation.WebListener;
import jakarta.servlet.http.HttpSessionEvent;
import jakarta.servlet.http.HttpSessionListener;

@WebListener
public class SessionListener implements HttpSessionListener {
    private static int nbrSessionActive = 0;

    @Override
    public void sessionCreated(HttpSessionEvent se) {
        nbrSessionActive++;
        se.getSession().getServletContext().setAttribute("nbrSessionActive", nbrSessionActive);
    }

    @Override
    public void sessionDestroyed(HttpSessionEvent se){
        nbrSessionActive--;
        se.getSession().getServletContext().setAttribute("nbrSessionActive", nbrSessionActive);
    }
}
