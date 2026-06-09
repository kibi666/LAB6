package com.example.servlet;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.Persistence;
import javax.persistence.TypedQuery;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.example.entity.Video;

@WebServlet("/bai3")
public class Bai3Servlet extends HttpServlet {
    EntityManager em = Persistence.createEntityManagerFactory("PolyOE").createEntityManager();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");

        if ("keyword".equals(action)) {
            String keyword = req.getParameter("keyword");
            TypedQuery<Video> query = em.createNamedQuery("Video.findByKeyword", Video.class);
            query.setParameter("keyword", "%" + keyword + "%");
            req.setAttribute("videos", query.getResultList());
        } 
        else if ("user".equals(action)) {
            String username = req.getParameter("username");
            TypedQuery<Video> query = em.createNamedQuery("Video.findByUser", Video.class);
            query.setParameter("id", username);
            req.setAttribute("videos", query.getResultList());
        } 
        else if ("range".equals(action)) {
            try {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                Date min = sdf.parse(req.getParameter("minDate"));
                Date max = sdf.parse(req.getParameter("maxDate"));
                
                TypedQuery<Video> query = em.createNamedQuery("Video.findInRange", Video.class);
                query.setParameter("min", min);
                query.setParameter("max", max);
                req.setAttribute("videos", query.getResultList());
            } catch (Exception e) {
                e.printStackTrace();
            }
        } 
        else if ("months".equals(action)) {
            String[] values = req.getParameterValues("month");
            if (values != null) {
                List<Integer> months = new ArrayList<>();
                for (String month : values) {
                    months.add(Integer.valueOf(month));
                }
                TypedQuery<Video> query = em.createNamedQuery("Video.findInMonths", Video.class);
                query.setParameter("months", months);
                req.setAttribute("videos", query.getResultList());
            }
        }

        req.getRequestDispatcher("/view/bai3.jsp").forward(req, resp);
    }
}
