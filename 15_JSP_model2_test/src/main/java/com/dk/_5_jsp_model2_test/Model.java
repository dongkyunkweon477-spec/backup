package com.dk._5_jsp_model2_test;

import javax.servlet.http.HttpServletRequest;

public class Model {

    public static void Info(HttpServletRequest request) {

        String name = request.getParameter("name");
        String age = request.getParameter("age");
        String gender = request.getParameter("rd");
        String[] interest = request.getParameterValues("int");

        String interest2 = "";

        for (String s : interest) {
            interest2 += s;
        }

        Bean b = new Bean(name,age,gender,interest2);
        System.out.println(b);
        request.setAttribute("bean",b);

    }

}



