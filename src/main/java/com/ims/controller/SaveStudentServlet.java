package com.ims.controller;

import java.io.File;
import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;

import com.ims.dao.StudentDAO;
import com.ims.dao.StudentDAOImpl;
import com.ims.dto.Student;
import com.ims.dto.User;

@WebServlet("/saveStudent")
@MultipartConfig
public class SaveStudentServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        if(session == null || session.getAttribute("user") == null){
            resp.sendRedirect("login.jsp");
            return;
        }

        User user = (User) session.getAttribute("user");

        StudentDAO dao = new StudentDAOImpl();

        // 🔥 NEW: Check if profile already exists
        if(dao.profileExists(user.getId())){
            resp.sendRedirect("student.jsp");
            return;
        }

        Student s = new Student();

        s.setCollege(req.getParameter("college"));
        s.setBranch(req.getParameter("branch"));

        // safer CGPA parsing
        try{
            s.setCgpa(Double.parseDouble(req.getParameter("cgpa")));
        }catch(Exception e){
            s.setCgpa(0);
        }

        s.setSkills(req.getParameter("skills"));

        // ===== File Upload =====
        Part part = req.getPart("resume");
        String fileName = part.getSubmittedFileName();

        String uploadPath = getServletContext().getRealPath("/") + "resumes";
        File uploadDir = new File(uploadPath);

        if(!uploadDir.exists()){
            uploadDir.mkdir();
        }

        part.write(uploadPath + File.separator + fileName);

        s.setResume(fileName);

        // 🔥 set user_id (foreign key)
        s.setUserId(user.getId());

        dao.save(s);

        resp.sendRedirect("studentDashboard.jsp");
    }
}