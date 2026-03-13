package com.ims.controller;

import java.io.IOException;

import com.ims.dao.StudentDAO;
import com.ims.dao.StudentDAOImpl;
import com.ims.dto.Student;
import com.ims.dto.User;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/studentProfile")
public class StudentProfileServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) {

        try{

            HttpSession session=req.getSession(false);

            if(session==null || session.getAttribute("user")==null){
                resp.sendRedirect("login.jsp");
                return;
            }

            User user=(User)session.getAttribute("user");

            StudentDAO dao=new StudentDAOImpl();

            int sid=dao.getStudentIdByUserId(user.getId());

            Student s=dao.getById(sid);

            req.setAttribute("student", s);

            req.getRequestDispatcher("studentProfile.jsp").forward(req, resp);

        }
        catch(Exception e){
            e.printStackTrace();
        }

    }
}