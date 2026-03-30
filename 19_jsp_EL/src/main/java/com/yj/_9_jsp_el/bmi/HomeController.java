package com.yj._9_jsp_el.bmi;

import java.io.*;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import javax.servlet.annotation.*;

@WebServlet(name = "bb", value = "/bmi")
public class HomeController extends HttpServlet {


    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {

        Model.Info(request);
        request.getRequestDispatcher("bmi/output.jsp").forward(request, response);

    }

    public void destroy() {
    }
}