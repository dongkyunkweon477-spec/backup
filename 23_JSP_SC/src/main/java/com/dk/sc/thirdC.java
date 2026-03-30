package com.dk.sc;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "thirdC", value = "/third-c")
public class thirdC extends HttpServlet {


    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        Model.printSC(request);
        request.getRequestDispatcher("third.jsp").forward(request,response);

    }
/*
     cookie - java에서 만든 값
     - 값 읽을때
        EL : ${cookie.쿠키이름.value}
        java :
 */




    public void destroy() {
    }
}