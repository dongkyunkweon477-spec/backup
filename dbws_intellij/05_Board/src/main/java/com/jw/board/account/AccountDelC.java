package com.jw.board.account;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "AccountDelC", value = "/user-delete")
public class AccountDelC extends HttpServlet {


    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
       AccountDAO.ADAO.delUser(request);

       response.sendRedirect("main");
    }

    public void destroy() {
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        if (AccountDAO.ADAO.delUser(request)) {

            // 삭제 성공 시
            response.sendRedirect("main");
        } else {


            // 아닐 때는
            response.sendRedirect("user-info");
        }
    }
}