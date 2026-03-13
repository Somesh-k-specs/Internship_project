package com.ims.controller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import com.ims.dao.CompanyDAO;
import com.ims.dao.CompanyDAOImpl;
import com.ims.dto.Company;
import com.ims.dto.User;

@WebServlet("/saveCompany")
public class SaveCompanyServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        // Prevent direct URL access without login
        if(session == null || session.getAttribute("user") == null){
            resp.sendRedirect("login.jsp");
            return;
        }

        User user = (User) session.getAttribute("user");

        Company c = new Company();
        c.setId(user.getId());
        c.setCompanyName(req.getParameter("company_name"));
        c.setLocation(req.getParameter("location"));
        c.setAbout(req.getParameter("about"));

        CompanyDAO dao = new CompanyDAOImpl();
        dao.save(c);

        /* IMPORTANT FIX */
        resp.sendRedirect("companyDashboard");   // instead of company.jsp
    }
}
