package com.ims.dao;

import java.sql.*;

import com.ims.dao.UserDAO;
import com.ims.dto.User;
import com.ims.util.DBConnection;

public class UserDAOImpl implements UserDAO {

    @Override
    public boolean register(User user) {
        try(Connection con = DBConnection.getConnection()) {

            String sql="insert into users(name,email,password,role) values(?,?,?,?)";
            PreparedStatement ps=con.prepareStatement(sql);

            ps.setString(1,user.getName());
            ps.setString(2,user.getEmail());
            ps.setString(3,user.getPassword());
            ps.setString(4,user.getRole());

            return ps.executeUpdate()>0;

        }catch(Exception e){ e.printStackTrace(); }
        return false;
    }

    @Override
    public User login(String email, String password) {
        try(Connection con=DBConnection.getConnection()){

            String sql="select * from users where email=? and password=?";
            PreparedStatement ps=con.prepareStatement(sql);

            ps.setString(1,email);
            ps.setString(2,password);

            ResultSet rs=ps.executeQuery();

            if(rs.next()){
                User u=new User();
                u.setId(rs.getInt("id"));
                u.setName(rs.getString("name"));
                u.setEmail(rs.getString("email"));
                u.setRole(rs.getString("role"));
                return u;
            }

        }catch(Exception e){e.printStackTrace();}
        return null;
    }

    @Override
    public User findById(int id) {
        try(Connection con=DBConnection.getConnection()){
            String sql="select * from users where id=?";
            PreparedStatement ps=con.prepareStatement(sql);
            ps.setInt(1,id);
            ResultSet rs=ps.executeQuery();

            if(rs.next()){
                User u=new User();
                u.setId(id);
                u.setName(rs.getString("name"));
                u.setEmail(rs.getString("email"));
                u.setRole(rs.getString("role"));
                return u;
            }
        }catch(Exception e){e.printStackTrace();}
        return null;
    }
}
