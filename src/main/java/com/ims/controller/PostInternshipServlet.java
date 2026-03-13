package com.ims.controller;

import java.io.IOException;
import java.sql.Date;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import com.ims.dao.InternshipDAO;
import com.ims.dao.InternshipDAOImpl;
import com.ims.dto.Internship;
import com.ims.dto.User;

@WebServlet("/postInternship")
public class PostInternshipServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        // login protection
        if(session == null || session.getAttribute("user") == null){
            resp.sendRedirect("login.jsp");
            return;
        }

        User user = (User) session.getAttribute("user");

        Internship i = new Internship();
        i.setCid(user.getId());
        i.setTitle(req.getParameter("title"));
        i.setDescription(req.getParameter("description"));
        i.setDuration(req.getParameter("duration"));

        // ===== stipend validation =====
        String stipendStr = req.getParameter("stipend");
        double stipend = 0;

        if(stipendStr != null && !stipendStr.trim().isEmpty()){
            stipend = Double.parseDouble(stipendStr);
        }
        i.setStipend(stipend);

        // ===== date validation =====
        String dateStr = req.getParameter("last_date");
        if(dateStr != null && !dateStr.trim().isEmpty()){
            i.setLastDate(Date.valueOf(dateStr));
        } else {
            i.setLastDate(null);
        }

        InternshipDAO dao = new InternshipDAOImpl();
        dao.save(i);

        /* IMPORTANT FIX */
        resp.sendRedirect("companyDashboard");
    }
}
