package com.ims.controller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.ims.dao.ApplicationDAO;
import com.ims.dao.ApplicationDAOImpl;

@WebServlet("/updateStatus")
public class UpdateStatusServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String aidParam = req.getParameter("aid");
        String status = req.getParameter("status");

        // Prevent crash if URL manually edited
        if(aidParam == null || status == null){
            resp.sendRedirect("company.jsp");
            return;
        }

        int aid = Integer.parseInt(aidParam);

        ApplicationDAO dao = new ApplicationDAOImpl();
        dao.updateStatus(aid, status);

        resp.sendRedirect("company.jsp");
    }
}
