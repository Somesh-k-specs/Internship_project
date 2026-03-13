package com.ims.controller;

import java.io.IOException;

import com.ims.dao.ApplicationDAO;
import com.ims.dao.ApplicationDAOImpl;
import com.ims.dao.StudentDAO;
import com.ims.dao.StudentDAOImpl;
import com.ims.dto.User;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/apply")
public class ApplyInternshipServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {

        HttpSession session = req.getSession(false);

        if(session == null || session.getAttribute("user") == null){
            resp.sendRedirect("login.jsp");
            return;
        }
        
        

        User user = (User) session.getAttribute("user");

        int iid = Integer.parseInt(req.getParameter("iid"));

        StudentDAO sdao = new StudentDAOImpl();
        int sid = sdao.getStudentIdByUserId(user.getId());

        ApplicationDAO dao = new ApplicationDAOImpl();

        boolean alreadyApplied = dao.isAlreadyApplied(iid, sid);

        if(alreadyApplied){
            resp.sendRedirect("viewInternships?msg=already");
        }
        else{

            // 🔥 INSERT APPLICATION
            boolean status = dao.apply(iid, sid);

            if(status){
                resp.sendRedirect("viewInternships?msg=applied");
            }else{
                resp.sendRedirect("viewInternships?msg=failed");
            }
        }
    }
}