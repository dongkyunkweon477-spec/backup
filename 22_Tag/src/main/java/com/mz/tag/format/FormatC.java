package com.mz.tag.format;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "FormatC", value = "/format")
public class FormatC extends HttpServlet {

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        FormatM.dataMaker(request);
        Snack.dataMaker2(request);
        request.setAttribute("content", "format/format.jsp");
        request.getRequestDispatcher("main.jsp").forward(request, response);
        request.getRequestDispatcher("format.jsp").forward(request, response);

    }
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
    }


    public void destroy() {
    }
}