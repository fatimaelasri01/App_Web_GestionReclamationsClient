package com.tp.tp2_elasri_fatima_mql.filter;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebFilter("/admin/*")
public class AdminFilter implements Filter {
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest)request;
        HttpServletResponse rep = (HttpServletResponse)response;

        HttpSession session = req.getSession(false);

        boolean admin = (session != null && "admin".equals((String)session.getAttribute("roleUtilisateur")));

        if(admin){
            chain.doFilter(request, response);
        }else{
            req.setAttribute("messageErreur", "vous etes pas autorisee d'acceder a la page admin");
            req.getRequestDispatcher("login.jsp").forward(req, rep);
        }
    }
}
