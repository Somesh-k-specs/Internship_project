package com.ims.controller;

import java.io.IOException;

import com.ims.dao.UserDAO;
import com.ims.dao.UserDAOImpl;
import com.ims.dto.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String email = req.getParameter("email");
        String pass = req.getParameter("password");

        UserDAO dao = new UserDAOImpl();
        User user = dao.login(email, pass);

        if (user != null) {

            HttpSession session = req.getSession();
            session.setAttribute("user", user);

            if ("ADMIN".equals(user.getRole()))
                resp.sendRedirect("admin.jsp");
            else if(user.getRole().equals("COMPANY")){
                resp.sendRedirect("companyDashboard");
            }

            else
            	resp.sendRedirect("studentDashboard.jsp");

        } else {
            resp.setContentType("text/html");
            resp.getWriter().println("<h3>Invalid Credentials</h3>");
        }
    }
}
