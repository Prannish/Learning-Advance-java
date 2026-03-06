package DAO;

import JavaBean.UserBean;
import DB.DBConnection;
import java.sql.*;

public class UserDAO {

    // Signup
    public boolean signup(UserBean user) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "INSERT INTO users(username,password) VALUES (?,?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, user.getUsername());
            ps.setString(2, user.getPassword());

            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    // Login
    public boolean login(UserBean user) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT * FROM users WHERE username=? AND password=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, user.getUsername());
            ps.setString(2, user.getPassword());

            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
