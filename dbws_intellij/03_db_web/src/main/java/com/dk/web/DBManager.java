package com.dk.web;

import java.sql.*;

public class DBManager {

    public static Connection connect() throws SQLException {
        String url = "jdbc:oracle:thin:@10.1.82.127:1521:XE";
        //     String url2 = "jdbc:oracle:thin:@eg6skguj9kvbijiu_medium?TNS_ADMIN=C:/mzz/Wallet_EG6SKGUJ9KVBIJIU";
        return DriverManager.getConnection(url, "c##dg1004", "dg1004");
    }

    public static void close(ResultSet rs, PreparedStatement ps, Connection c) {
        try {


            if (rs != null) {
                rs.close();
            }
            ps.close();
            c.close();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }}
