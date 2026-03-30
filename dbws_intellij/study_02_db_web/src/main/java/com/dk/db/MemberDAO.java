package com.dk.db;

import javax.servlet.http.HttpServletRequest;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class MemberDAO {
    public static void getAllMember(HttpServletRequest request) {

        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;


        try {

            conn = DBManager.connect();
            String sql = "select * from member_test";
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            ArrayList<MemberDTO> members = new ArrayList<>();
            while (rs.next()) {
                int no = rs.getInt("m_no");
                String name = rs.getString("m_name");
                int age =  rs.getInt("m_age");
                MemberDTO memberDTO = new MemberDTO(no,name,age);
                members.add(memberDTO);
            }

            request.setAttribute("members", members);



        } catch (Exception e) {
            e.printStackTrace();
        }  finally {
            DBManager.close(rs,pstmt,conn);
        }

    }

    public static void insertMember(HttpServletRequest request) {

        Connection conn = null;
        PreparedStatement pstmt = null;


        try {

            conn = DBManager.connect();
            String sql = "insert into member_test values(member_test_seq.nextval, ?,?)";
            pstmt = conn.prepareStatement(sql);
                        String name =request.getParameter("n");
                        int age = Integer.parseInt(request.getParameter("a"));

            pstmt.setString(1, name);
            pstmt.setInt(2, age);

            if (pstmt.executeUpdate() == 1) {
                System.out.println("add member success");
            };


            }
        catch (Exception e) {
            e.printStackTrace();
        }  finally {
            DBManager.close(null,pstmt,conn);
        }

    }


    public static void deleteMember(HttpServletRequest request) {

        Connection conn = null;
        PreparedStatement pstmt = null;


        try {

            conn = DBManager.connect();
            String sql = "delete from member_test where m_no=?";
            pstmt = conn.prepareStatement(sql);
            String no =request.getParameter("num");
            pstmt.setInt(1, Integer.parseInt(no));

            if (pstmt.executeUpdate() == 1) {
                System.out.println("delete member success");
            };


        }
        catch (Exception e) {
            e.printStackTrace();
        }  finally {
            DBManager.close(null,pstmt,conn);
        }

    }
    public static void updateMember(HttpServletRequest request) {

        Connection conn = null;
        PreparedStatement pstmt = null;
        String sql = "update member_test set m_name=? where m_no=?";


        try {

            conn = DBManager.connect();
            pstmt = conn.prepareStatement(sql);
            String name =request.getParameter("name");
            String num = request.getParameter("num");

            pstmt.setString(1, name);
            pstmt.setString(2, num);
            if (pstmt.executeUpdate() == 1) {
                System.out.println("update member success");
            };


        }
        catch (Exception e) {
            e.printStackTrace();
        }  finally {
            DBManager.close(null,pstmt,conn);
        }

    }




}