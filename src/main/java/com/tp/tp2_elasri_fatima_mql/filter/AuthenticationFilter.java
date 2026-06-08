package com.tp.tp2_elasri_fatima_mql.filter;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebFilter(urlPatterns={"/admin/*", "/user/*"})
public class AuthenticationFilter implements Filter {
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest)request;
        HttpServletResponse rep = (HttpServletResponse)response;

        HttpSession session = req.getSession(false);

        boolean sessionValide = (session != null && session.getAttribute("idUtilisateur") != null);

        if(sessionValide){
            chain.doFilter(request, response);
        }else{
            req.getRequestDispatcher("login.jsp").forward(req, rep);
        }

    }
}
