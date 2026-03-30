package com.jw.board.account;

import com.jw.board.main.DBManager;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AccountDAO {

    public static final AccountDAO ADAO = new AccountDAO();

    private AccountDAO() {
    }

    public  boolean loginCheck(HttpServletRequest request){
        AccountVO user= (AccountVO) request.getSession().getAttribute("user");
        if (user!=null){
            request.setAttribute("loginPage","jsp/account/loginOK.jsp");
            return true;
        }else {
            request.setAttribute("loginPage","jsp/account/login.jsp");
            return false;
        }
    }

    public  void login(HttpServletRequest request){
        // 1. 값 or db
       String id= request.getParameter("id");
        String pw = request.getParameter("pw");

       // db 여기에 있는 계정이랑 비교
        Connection con =null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        String sql = "select * from login_test where l_id=?";
        if(id == null){
            id=(String)request.getAttribute("iddd");
        }
        try {
            con=DBManager.connect();
            pstmt = con.prepareStatement(sql);
            pstmt.setString(1, id);

            rs = pstmt.executeQuery();
            String msg = null;
            if(rs.next()){
                if(rs.getString("l_pw").equals(pw)){
                    // 로그인 성공
                    System.out.println("로그인 성공");
                    msg = "로그인 성공";

                    AccountVO accountVO = new AccountVO();
                    accountVO.setId(rs.getString("l_id"));
                    accountVO.setPw(rs.getString("l_pw"));
                    accountVO.setName(rs.getString("l_name"));
                    //request.setAttribute("user",accountVO);
                    HttpSession hs = request.getSession();
                    hs.setAttribute("user",accountVO);
                    hs.setMaxInactiveInterval(5 * 60);
                }else {
                    // 비번 에러
                    System.out.println("비번 에러");
                    msg = "비번 에러";

                }
            }else {
                // 유저 없음
                System.out.println("유저 없음");
                msg = "유저 없음";

            }
                request.setAttribute("msg",msg);


        }catch (Exception e){
            e.printStackTrace();
        }finally {
        DBManager.close(con,pstmt,rs);
        }

    }

    public  void logout(HttpServletRequest request) {
       HttpSession session= request.getSession();
       // session.invalidate(); 초기화
        session.removeAttribute("user"); //어트리뷰트 삭제
//        session.setAttribute("user",null); 동일 어트리뷰트 없는 걸로

    }

    public  boolean  delUser(HttpServletRequest request) {
        //1. 값 or db
       AccountVO user = (AccountVO) request.getSession().getAttribute("user");
        Connection con = null;
        PreparedStatement pstmt = null;
        String sql = "delete from login_test where l_id=?";
        try {
            if (user.getPw().equals(request.getParameter("pw"))){
            con = DBManager.connect();
            pstmt = con.prepareStatement(sql);
            pstmt.setString(1, user.getId());
            if (pstmt.executeUpdate()==1) {
                System.out.println("delete success");
                logout(request);
                return  true;
            }
            }else {
                return false;
            }
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            DBManager.close(con,pstmt,null);
        }
        return false;
    }

    public  void editUser(HttpServletRequest request) {
        AccountVO user = (AccountVO) request.getSession().getAttribute("user");
        Connection con = null;
        PreparedStatement pstmt = null;
        String sql = "update login_test set l_pw=?, l_name=? where l_id=?";
        try {

                con = DBManager.connect();
                pstmt = con.prepareStatement(sql);
                String name = request.getParameter("name");
                String pw = request.getParameter("pw");

                pstmt.setString(1,pw);
                pstmt.setString(2,name);
                pstmt.setString(3,user.getId());

                pstmt.setString(1, user.getId());
                if (pstmt.executeUpdate()==1) {
                    System.out.println("update success");
                    request.setAttribute("iddd",user.getId());
                    // 로그인 다시 해주기
                    // login(request);
                    // 세션 업데이트
                    user.setName(name);
                    user.setPw(pw);
                }

        }catch (Exception e){
            e.printStackTrace();
        }finally {
            DBManager.close(con,pstmt,null);
        }

    }
}
