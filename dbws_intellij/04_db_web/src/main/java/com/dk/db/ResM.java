package com.dk.db;

import com.dk.web.DBManager;
import com.oreilly.servlet.MultipartRequest;
import com.oreilly.servlet.multipart.DefaultFileRenamePolicy;

import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ResM {
    public static void showAllRes(HttpServletRequest request) {
        // 값 or db

        Connection con = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            String sql = "select * from ResM";
            con = com.dk.web.DBManager.connect();
            pstmt = con.prepareStatement(sql);
            rs = pstmt.executeQuery();

            ResV0 resV0 = null;
            ArrayList<ResV0> restaurants = new ArrayList<>();
            while (rs.next()) {
                resV0 = new ResV0();
                resV0.setNo(rs.getInt("r_no"));
                resV0.setName(rs.getString("r_name"));
                resV0.setPlace(rs.getString("r_place"));
                resV0.setImg(rs.getString("r_img"));

                restaurants.add(resV0);
            }
            request.setAttribute("restaurants", restaurants);

        }
        catch (
                SQLException e
        ){
            e.printStackTrace();}
        finally{}




    }

    public static void addRes(HttpServletRequest request) {
    //1. 값 받기 db 세팅
        String savePath = request.getSession().getServletContext().getRealPath("upload");


        Connection con = null;
        PreparedStatement pstmt = null;

        try {
            MultipartRequest mr = new MultipartRequest(request, savePath, 1024*1024*20,
            "utf-8", new DefaultFileRenamePolicy());

           String name = mr.getParameter("name");
            String place = mr.getParameter("place");
            String img = mr.getFilesystemName("img");

            Connection sql = "insert into "

            con = DBManager.connect();
            pstmt = con.prepareStatement(sql);
            pstmt.setString(1, name);
            pstmt.setString(2, place);
            pstmt.setString(3, img);

            if(pstmt.executeUpdate() == 1){
                System.out.println("add success");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            com.dk.web.DBManager.close(null, pstmt,con);
        }

        request.getParameter("name");

    }
}
