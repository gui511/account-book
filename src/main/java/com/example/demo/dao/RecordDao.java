package com.example.demo.dao;
import com.example.demo.util.DBUtil;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.example.demo.domain.Record;

public class RecordDao {
    //新增收支记录
    public int addRecord(Record record){
        Connection conn = DBUtil.getConn();
        String sql = "INSERT INTO record(type,money,note,user_id) VALUES(?,?,?,?)";
        int rows = 0;
        try {
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1,record.getType());
            pstmt.setDouble(2,record.getMoney());
            pstmt.setString(3,record.getNote());
            pstmt.setInt(4,record.getUserId());
            rows = pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        DBUtil.close(conn);
        return rows;
    }

    //查询该用户所有收支
    public List<Record> findAllByUserId(int userId){
        List<Record> list = new ArrayList<>();
        Connection conn = DBUtil.getConn();
        String sql = "SELECT type,money,note,create_time FROM record WHERE user_id=?";
        try {
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1,userId);
            ResultSet rs = pstmt.executeQuery();
            while(rs.next()){
                String type = rs.getString("type");
                double money = rs.getDouble("money");
                String note = rs.getString("note");
                Record r = new Record(type,money,note,userId);
                r.setCreateTime(rs.getTimestamp("create_time"));
                list.add(r);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        DBUtil.close(conn);
        return list;
    }
}

