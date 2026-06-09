package com.example.servlet;

import java.io.IOException;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.Persistence;
import javax.persistence.TypedQuery;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.example.entity.Favorite;
import com.example.entity.Report;
import com.example.entity.User;
import com.example.entity.Video;

@WebServlet("/bai2")
public class Bai2Servlet extends HttpServlet {
    EntityManager em = Persistence.createEntityManagerFactory("PolyOE").createEntityManager(); 

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        
        if ("timTheoUser".equals(action)) {
            String username = req.getParameter("username");
            User user = em.find(User.class, username);
            if(user != null) {
                List<Favorite> favorites = user.getFavorites();
                req.setAttribute("user", user);
                req.setAttribute("favorites", favorites);
            }
        } 
        else if ("timTheoKeyword".equals(action)) {
            String keyword = req.getParameter("keyword");
            String jpql = "SELECT DISTINCT o.video FROM Favorite o WHERE o.video.title LIKE :keyword";
            TypedQuery<Video> query = em.createQuery(jpql, Video.class);
            query.setParameter("keyword", "%" + keyword + "%");
            req.setAttribute("videos", query.getResultList());
        } 
        else if ("timNguoiDung".equals(action)) {
            String videoId = req.getParameter("videoId");
            String jpql = "SELECT o.user FROM Favorite o WHERE o.video.id = :vid";
            TypedQuery<User> query = em.createQuery(jpql, User.class);
            query.setParameter("vid", videoId);
            req.setAttribute("users", query.getResultList());
        } 
        else if ("locYeuThich".equals(action)) {
            boolean favorite = Boolean.parseBoolean(req.getParameter("favorite"));
            String jpql = favorite ? "SELECT o FROM Video o WHERE o.favorites IS NOT EMPTY" 
                                   : "SELECT o FROM Video o WHERE o.favorites IS EMPTY";
            TypedQuery<Video> query = em.createQuery(jpql, Video.class);
            req.setAttribute("videos", query.getResultList());
        } 
        else if ("tongHop".equals(action)) {
            String jpql = "SELECT new com.example.entity.Report(o.video.title, count(o), max(o.likeDate), min(o.likeDate)) "
                        + " FROM Favorite o GROUP BY o.video.title";
            TypedQuery<Report> query = em.createQuery(jpql, Report.class);
            req.setAttribute("reports", query.getResultList());
        }

        req.getRequestDispatcher("/view/bai2.jsp").forward(req, resp);
    }
}
