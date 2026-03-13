package com.ims.controller;

import java.io.IOException;

import com.ims.dao.CompanyDAO;
import com.ims.dao.CompanyDAOImpl;
import com.ims.dto.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/companyDashboard")
public class CompanyDashboardServlet extends HttpServlet {

protected void doGet(HttpServletRequest req,HttpServletResponse res)
throws ServletException,IOException{

    User user=(User)req.getSession().getAttribute("user");
    if(user==null){
        res.sendRedirect("login.jsp");
        return;
    }

    CompanyDAO dao=new CompanyDAOImpl();

    boolean exists=dao.companyExists(user.getId());

    req.setAttribute("profileExists",exists);

    req.getRequestDispatcher("company.jsp").forward(req,res);
}
}

