package com.ims.dao;

import java.sql.*;
import java.util.*;

import com.ims.dao.ApplicationDAO;
import com.ims.dto.Application;
import com.ims.util.DBConnection;

public class ApplicationDAOImpl implements ApplicationDAO {

    @Override
    public boolean apply(int iid, int sid) {
        try(Connection con=DBConnection.getConnection()){

            String sql="insert into application(iid,sid,status,apply_date) values(?,?,?,curdate())";
            PreparedStatement ps=con.prepareStatement(sql);
            ps.setInt(1,iid);
            ps.setInt(2,sid);
            ps.setString(3,"APPLIED");

            return ps.executeUpdate()>0;

        }catch(Exception e){e.printStackTrace();}
        return false;
    }

    @Override
    public boolean updateStatus(int aid, String status) {
        try(Connection con=DBConnection.getConnection()){
            String sql="update application set status=? where aid=?";
            PreparedStatement ps=con.prepareStatement(sql);
            ps.setString(1,status);
            ps.setInt(2,aid);
            return ps.executeUpdate()>0;
        }catch(Exception e){e.printStackTrace();}
        return false;
    }

    @Override
    public List<Application> getByStudent(int sid) {

        List<Application> list = new ArrayList<>();

        try(Connection con = DBConnection.getConnection()){

            String sql = "SELECT a.aid, i.title, c.company_name, i.stipend, a.status, a.apply_date "
                       + "FROM application a "
                       + "JOIN internship i ON a.iid = i.iid "
                       + "JOIN company c ON i.cid = c.cid "
                       + "WHERE a.sid = ?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, sid);

            ResultSet rs = ps.executeQuery();

            while(rs.next()){

                Application a = new Application();

                a.setAid(rs.getInt("aid"));
                a.setTitle(rs.getString("title"));
                a.setCompanyName(rs.getString("company_name"));
                a.setStipend(rs.getInt("stipend"));
                a.setStatus(rs.getString("status"));
                a.setApplyDate(rs.getDate("apply_date"));

                list.add(a);
            }

        }catch(Exception e){
            e.printStackTrace();
        }

        return list;
    }

    // ✅ NEW METHOD ADDED (Do not remove)
    public boolean isAlreadyApplied(int iid, int sid) {

        try(Connection con = DBConnection.getConnection()){

            String sql = "select * from application where iid=? and sid=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, iid);
            ps.setInt(2, sid);

            ResultSet rs = ps.executeQuery();

            if(rs.next()){
                return true;
            }

        }catch(Exception e){
            e.printStackTrace();
        }

        return false;
    }
}