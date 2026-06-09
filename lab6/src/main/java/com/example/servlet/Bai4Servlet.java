package com.example.servlet;

import java.io.IOException;

import javax.persistence.EntityManager;
import javax.persistence.Persistence;
import javax.persistence.StoredProcedureQuery;
import javax.persistence.TypedQuery;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.example.entity.Video;

@WebServlet("/bai4")
public class Bai4Servlet extends HttpServlet {
    EntityManager em = Persistence.createEntityManagerFactory("PolyOE").createEntityManager();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");

        if ("random".equals(action)) {
            TypedQuery<Video> query = em.createNamedQuery("Video.random10", Video.class);
            req.setAttribute("videos", query.getResultList());
        } 
        else if ("byYear".equals(action)) {
            Integer year = Integer.valueOf(req.getParameter("year"));
            StoredProcedureQuery query = em.createStoredProcedureQuery("Report.favoriteByYear");
            query.setParameter("year", year);
            req.setAttribute("reports", query.getResultList());
        }

        req.getRequestDispatcher("/view/bai4.jsp").forward(req, resp);
    }
}
