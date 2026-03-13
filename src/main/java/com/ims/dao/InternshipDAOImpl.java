package com.ims.dao;

import java.sql.*;
import java.util.*;

import com.ims.dto.Internship;
import com.ims.util.DBConnection;

public class InternshipDAOImpl implements InternshipDAO {

    @Override
    public boolean save(Internship i) {
        try(Connection con=DBConnection.getConnection()){

            String sql="insert into internship(cid,title,description,stipend,duration,last_date) values(?,?,?,?,?,?)";
            PreparedStatement ps=con.prepareStatement(sql);

            ps.setInt(1,i.getCid());
            ps.setString(2,i.getTitle());
            ps.setString(3,i.getDescription());
            ps.setDouble(4,i.getStipend());
            ps.setString(5,i.getDuration());
            ps.setDate(6,i.getLastDate());

            return ps.executeUpdate()>0;

        }catch(Exception e){e.printStackTrace();}
        return false;
    }

    @Override
    public List<Internship> getAll() {

        List<Internship> list=new ArrayList<>();

        try(Connection con=DBConnection.getConnection()){
            String sql="select * from internship";
            PreparedStatement ps=con.prepareStatement(sql);
            ResultSet rs=ps.executeQuery();

            while(rs.next()){
                Internship i=new Internship();
                i.setIid(rs.getInt("iid"));
                i.setCid(rs.getInt("cid"));
                i.setTitle(rs.getString("title"));
                i.setDescription(rs.getString("description"));
                i.setStipend(rs.getDouble("stipend"));
                i.setDuration(rs.getString("duration"));
                i.setLastDate(rs.getDate("last_date"));
                list.add(i);
            }

        }catch(Exception e){e.printStackTrace();}
        return list;
    }

    /* NEW METHOD ADDED */
    @Override
    public List<Internship> getByCompanyId(int cid) {

        List<Internship> list=new ArrayList<>();

        try(Connection con=DBConnection.getConnection()){

            String sql="select * from internship where cid=?";
            PreparedStatement ps=con.prepareStatement(sql);
            ps.setInt(1,cid);

            ResultSet rs=ps.executeQuery();

            while(rs.next()){
                Internship i=new Internship();
                i.setIid(rs.getInt("iid"));
                i.setCid(rs.getInt("cid"));
                i.setTitle(rs.getString("title"));
                i.setDescription(rs.getString("description"));
                i.setStipend(rs.getDouble("stipend"));
                i.setDuration(rs.getString("duration"));
                i.setLastDate(rs.getDate("last_date"));
                list.add(i);
            }

        }catch(Exception e){e.printStackTrace();}

        return list;
    }
}
