package com.tp.tp2_elasri_fatima_mql.listener;

import jakarta.servlet.annotation.WebListener;
import jakarta.servlet.http.HttpSessionAttributeListener;
import jakarta.servlet.http.HttpSessionBindingEvent;

@WebListener
public class SessionAttributeListener implements HttpSessionAttributeListener {
    @Override
    public void attributeAdded(HttpSessionBindingEvent event) {
        if("idUtilisateur".equals(event.getName()))
            System.out.println("ajout d utilisateur a la session");
    }

    @Override
    public void attributeRemoved(HttpSessionBindingEvent event) {
        if("idUtilisateur".equals(event.getName()))
            System.out.println("suppresion d utilisateur de la session");
    }
}
