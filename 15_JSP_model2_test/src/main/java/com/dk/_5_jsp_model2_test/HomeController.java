package com.dk._5_jsp_model2_test;

import java.io.*;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import javax.servlet.annotation.*;

@WebServlet(name = "HomeController", value = "/HomeController")
public class HomeController extends HttpServlet {


    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {

        Model.Info(request);
        request.getRequestDispatcher("output.jsp").forward(request, response);

    }

    public void destroy() {
    }
}