package com.ims.controller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.ims.dao.UserDAO;
import com.ims.dao.UserDAOImpl;
import com.ims.dto.User;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String name = req.getParameter("name");
        String email = req.getParameter("email");
        String pass = req.getParameter("password");
        String role = req.getParameter("role");

        User user = new User(name, email, pass, role);

        UserDAO dao = new UserDAOImpl();

        if (dao.register(user)) {
            resp.sendRedirect("login.jsp");
        } else {
            resp.setContentType("text/html");
            resp.getWriter().println("<h3 style='color:red;text-align:center'>Registration Failed</h3>");
        }
    }
}
