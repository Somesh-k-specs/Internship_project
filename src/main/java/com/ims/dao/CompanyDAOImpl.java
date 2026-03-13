package com.ims.dao;

import java.sql.*;

import com.ims.dto.Company;
import com.ims.util.DBConnection;

public class CompanyDAOImpl implements CompanyDAO {

    @Override
    public boolean save(Company c) {
        try(Connection con=DBConnection.getConnection()){

            // FIXED: specify column names
            String sql="insert into company(cid,company_name,location,about) values(?,?,?,?)";
            PreparedStatement ps=con.prepareStatement(sql);

            ps.setInt(1,c.getId());
            ps.setString(2,c.getCompanyName());
            ps.setString(3,c.getLocation());
            ps.setString(4,c.getAbout());

            return ps.executeUpdate()>0;

        }catch(Exception e){e.printStackTrace();}
        return false;
    }

    @Override
    public Company getById(int cid) {
        try(Connection con=DBConnection.getConnection()){
            String sql="select * from company where cid=?";
            PreparedStatement ps=con.prepareStatement(sql);
            ps.setInt(1,cid);
            ResultSet rs=ps.executeQuery();

            if(rs.next()){
                Company c=new Company();
                c.setId(cid);
                c.setCompanyName(rs.getString("company_name"));
                c.setLocation(rs.getString("location"));
                c.setAbout(rs.getString("about"));
                return c;
            }
        }catch(Exception e){e.printStackTrace();}
        return null;
    }

    @Override
    public boolean companyExists(int id) {

        try(Connection con = DBConnection.getConnection()){

            String sql = "select cid from company where cid=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            return rs.next();

        }catch(Exception e){
            e.printStackTrace();
        }

        return false;
    }
}
