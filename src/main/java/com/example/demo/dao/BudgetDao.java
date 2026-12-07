package com.example.demo.dao;
import com.example.demo.util.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.example.demo.domain.Budget;

public class BudgetDao {
    //设置/更新预算
    public int setBudget(Budget budget){
        Connection conn = DBUtil.getConn();
        //存在就更新，不存在新增
        String sql = "REPLACE INTO budget(budget_money,user_id) VALUES(?,?)";
        int rows = 0;
        try {
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setDouble(1,budget.getBudgetMoney());
            pstmt.setInt(2,budget.getUserId());
            rows = pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        DBUtil.close(conn);
        return rows;
    }

    //查询用户预算
    public Double getBudgetByUserId(int userId){
        Connection conn = DBUtil.getConn();
        String sql = "SELECT budget_money FROM budget WHERE user_id=?";
        Double budget = null;
        try {
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1,userId);
            ResultSet rs = pstmt.executeQuery();
            if(rs.next()){
                budget = rs.getDouble("budget_money");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        DBUtil.close(conn);
        return budget;
    }
}

