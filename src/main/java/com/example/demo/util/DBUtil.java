package com.example.demo.util;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtil {
    // 从环境变量读取，方便部署
    private static final String URL = System.getenv("DB_URL");
    private static final String USER = System.getenv("DB_USER");
    private static final String PWD = System.getenv("DB_PWD");

    public static Connection getConn(){
        Connection conn = null;
        try {
            // 1. 驱动类名改为 PostgreSQL
            Class.forName("org.postgresql.Driver");
            // 2. 获取连接
            conn = DriverManager.getConnection(URL, USER, PWD);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return conn;
    }

    public static void close(Connection conn){
        if(conn!=null){
            try {
                conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}

