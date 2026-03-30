package com.dk.db;

import java.io.*;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import javax.servlet.annotation.*;

@WebServlet(name = "helloServlet", value = "/show-all")
public class HelloServlet extends HttpServlet {


    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        UserDAO.showAllPeople(request);
        request.getRequestDispatcher("output.jsp").forward(request,response);
    }
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        {
            //등록하는 일
            UserDAO.addPeople(request);
            //어디로?
            UserDAO.showAllPeople(request);
            request.getRequestDispatcher("output.jsp").forward(request,response);

        }
    }}
