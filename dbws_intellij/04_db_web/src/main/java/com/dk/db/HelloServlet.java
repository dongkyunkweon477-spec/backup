package com.dk.db;

import java.io.*;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import javax.servlet.annotation.*;

@WebServlet(name = "helloServlet", value = "/show")
public class HelloServlet extends HttpServlet {
    private String message;

    public void init() {
        message = "Hello World!";
    }

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        // 전체 조회 하는 일
        ResM.showAllRes(request);

        //어디로?
        request.getRequestDispatcher("index.jsp").forward(request,response);
    }
    public void destroy() {
    }
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        ResM.addRes(request);
        response.sendRedirect("show");
    }
}