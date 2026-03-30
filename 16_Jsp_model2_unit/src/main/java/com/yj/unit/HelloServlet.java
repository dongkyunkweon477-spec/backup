package com.yj.unit;

import lombok.SneakyThrows;

import java.io.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;

@WebServlet(name = "helloServlet", value = "/hello-servlet")
public class HelloServlet extends HttpServlet {


    @SneakyThrows
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
       //일
        UnitModel.calc(request);

        // 어디로
        request.getRequestDispatcher("output.jsp").forward(request, response);


    }

    public void destroy() {
    }
}