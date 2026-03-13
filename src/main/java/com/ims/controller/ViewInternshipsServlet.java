package com.ims.controller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import com.ims.dao.InternshipDAO;
import com.ims.dao.InternshipDAOImpl;
import com.ims.dto.User;

@WebServlet("/viewInternships")
public class ViewInternshipsServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        if(session == null || session.getAttribute("user") == null){
            resp.sendRedirect("login.jsp");
            return;
        }

        User user = (User) session.getAttribute("user");

        InternshipDAO dao = new InternshipDAOImpl();

        // 🔥 MAIN LOGIC
        if("COMPANY".equalsIgnoreCase(user.getRole())){
            req.setAttribute("internships", dao.getByCompanyId(user.getId()));
        }else{
            req.setAttribute("internships", dao.getAll());
        }

        req.getRequestDispatcher("viewInternships.jsp").forward(req, resp);
    }
}
