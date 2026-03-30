package com.dk.web;

import java.io.*;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import javax.servlet.annotation.*;

@WebServlet(name = "helloServlet", value = "/all")
public class HelloServlet extends HttpServlet {

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
    MemberDAO.getAllMember(request);
    request.getRequestDispatcher("member_list.jsp").forward(request,response);

    }
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
    //등록하는 일
        MemberDAO.addMember(request);
        // 어디로?
    MemberDAO.getAllMember(request);
    request.getRequestDispatcher("member_list.jsp").forward(request,response);

//        response.sendRedirect("all");

    }
    public void destroy() {
    }
}