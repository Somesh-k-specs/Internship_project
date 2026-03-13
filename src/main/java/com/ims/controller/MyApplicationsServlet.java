package com.ims.controller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import com.ims.dao.ApplicationDAO;
import com.ims.dao.ApplicationDAOImpl;
import com.ims.dto.User;

@WebServlet("/myApplications")
public class MyApplicationsServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        // Safety check (prevents NullPointerException if not logged in)
        if(session == null || session.getAttribute("user") == null){
            resp.sendRedirect("login.jsp");
            return;
        }

        User user = (User) session.getAttribute("user");

        ApplicationDAO dao = new ApplicationDAOImpl();
        req.setAttribute("apps", dao.getByStudent(user.getId()));

        req.getRequestDispatcher("myApplications.jsp").forward(req, resp);
    }
}
