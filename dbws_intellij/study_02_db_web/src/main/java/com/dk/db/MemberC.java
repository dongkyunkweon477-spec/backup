package com.dk.db;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "MemberC", value = "/MemberC")
public class MemberC extends HttpServlet {


    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        MemberDAO.deleteMember(request);
        MemberDAO.getAllMember(request);
        request.getRequestDispatcher("output.jsp").forward(request,response);
    } public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        MemberDAO.updateMember(request);
        MemberDAO.getAllMember(request);
        request.getRequestDispatcher("output.jsp").forward(request,response);


    }

    public void destroy() {
    }
}