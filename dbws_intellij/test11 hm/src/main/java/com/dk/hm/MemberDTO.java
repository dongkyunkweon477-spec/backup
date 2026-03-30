package com.dk.hm;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class MemberDTO {
    public static void showAllMember() {


        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;


        try{conn = DBManager.connect();
            String sql = "insert into member_test values(member_test_seq.nextval, ?,?)";
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            ArrayList<MemberDTO> members = new ArrayList<>();





        } catch (Exception e) {

            e.printStackTrace();
        }  finally {

        }

    }
}
