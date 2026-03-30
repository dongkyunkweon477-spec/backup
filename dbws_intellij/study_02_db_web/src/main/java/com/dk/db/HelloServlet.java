package com.dk.db;

import java.io.*;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import javax.servlet.annotation.*;

@WebServlet(name = "helloServlet", value = "/all")
public class HelloServlet extends HttpServlet {


    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        MemberDAO.getAllMember(request);
        request.getRequestDispatcher("output.jsp").forward(request,response);
    } public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        MemberDAO.insertMember(request);
        MemberDAO.getAllMember(request);
        request.getRequestDispatcher("output.jsp").forward(request,response);
    }

    public void destroy() {
    }
}