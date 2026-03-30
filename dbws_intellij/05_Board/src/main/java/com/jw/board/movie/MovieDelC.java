package com.jw.board.movie;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(value = "/del")
public class MovieDelC extends HttpServlet {


    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
            // 삭제 하는 일
            MovieDAO.MDAO.delMovie(request);
            // 어디로?
            response.sendRedirect("movie");
    }

    public void destroy() {
    }
}