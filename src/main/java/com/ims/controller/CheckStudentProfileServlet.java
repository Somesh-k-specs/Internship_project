package com.ims.controller;

import java.io.IOException;

import com.ims.dao.StudentDAO;
import com.ims.dao.StudentDAOImpl;
import com.ims.dto.User;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/checkStudentProfile")
public class CheckStudentProfileServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {

        HttpSession session = req.getSession(false);

        if(session == null || session.getAttribute("user") == null){
            resp.sendRedirect("login.jsp");
            return;
        }

        User user = (User) session.getAttribute("user");

        StudentDAO dao = new StudentDAOImpl();
        int sid = dao.getStudentIdByUserId(user.getId());

        if(sid == 0){

            // new student → show profile form
            resp.sendRedirect("studentDashboard.jsp");

        }else{

            // existing student → open internships directly
            resp.sendRedirect("viewInternships");

        }
    }
}