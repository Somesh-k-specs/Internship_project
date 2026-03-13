
package com.ims.dao;

import java.sql.*;

import com.ims.dao.StudentDAO;
import com.ims.dto.Student;
import com.ims.util.DBConnection;

public class StudentDAOImpl implements StudentDAO {

    @Override
    public boolean save(Student s) {
        try(Connection con=DBConnection.getConnection()){

        	String sql = "INSERT INTO student(user_id, college, branch, cgpa, skills, resume) VALUES (?,?,?,?,?,?)";
            PreparedStatement ps=con.prepareStatement(sql);

            ps.setInt(1, s.getUserId());
            ps.setString(2, s.getCollege());
            ps.setString(3, s.getBranch());
            ps.setDouble(4, s.getCgpa());
            ps.setString(5, s.getSkills());
            ps.setString(6, s.getResume());

            return ps.executeUpdate()>0;

        }catch(Exception e){e.printStackTrace();}
        return false;
    }

    @Override
    public Student getById(int sid) {
        try(Connection con=DBConnection.getConnection()){
            String sql="select * from student where sid=?";
            PreparedStatement ps=con.prepareStatement(sql);
            ps.setInt(1,sid);
            ResultSet rs=ps.executeQuery();

            if(rs.next()){
                Student s=new Student();
                s.setSid(sid);
                s.setCollege(rs.getString("college"));
                s.setBranch(rs.getString("branch"));
                s.setCgpa(rs.getDouble("cgpa"));
                s.setSkills(rs.getString("skills"));
                s.setResume(rs.getString("resume"));
                return s;
            }

        }catch(Exception e){e.printStackTrace();}
        return null;
    }
    @Override
    public int getStudentIdByUserId(int userId) {

        int sid = 0;

        try (Connection con = DBConnection.getConnection()) {

            String sql = "SELECT sid FROM student WHERE user_id = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                sid = rs.getInt("sid");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return sid;
    }
    
    @Override
    public boolean profileExists(int userId) {

        boolean exists = false;

        try{
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                "select * from student where user_id=?"
            );

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            if(rs.next()){
                exists = true;
            }

        }catch(Exception e){
            e.printStackTrace();
        }

        return exists;
    }
}
