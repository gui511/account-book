package com.example.demo.dao;
import com.example.demo.util.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.example.demo.domain.User;

public class UserDao {
    //注册用户
    public int register(User user){
        Connection conn = DBUtil.getConn();
        String sql = "INSERT INTO user_info(username,password) VALUES(?,?)";
        int rows = 0;
        try {
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, user.getUsername());
            pstmt.setString(2, user.getPassword());
            rows = pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        DBUtil.close(conn);
        return rows;
    }

    //登录查询，返回用户id，失败返回null
    public Integer login(String username,String pwd){
        Connection conn = DBUtil.getConn();
        String sql = "SELECT id FROM user_info WHERE username=? AND password=?";
        Integer uid = null;
        try {
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1,username);
            pstmt.setString(2,pwd);
            ResultSet rs = pstmt.executeQuery();
            if(rs.next()){
                uid = rs.getInt("id");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        DBUtil.close(conn);
        return uid;
    }
}
