package com.yj.bmi;

import javax.servlet.http.HttpServletRequest;

public class BmiModel {
    public static void calc(HttpServletRequest request) {
        // 값 받기
        String name = request.getParameter("name");

        double height = Double.parseDouble(request.getParameter("height"));
        double weight = Double.parseDouble(request.getParameter("weight"));

        // 계산
        double h = height / 100.0;
        double result=weight/(h*h);

        // 결과 저장

        String level="";

        if (result < 18.5) {
            level = "저체중";
        }

        else if (result < 23) {
            level = "정상";
        } else if (result < 25) {
            level = "비만 전 단계";
        } else if (result < 30) {
            level = "1단계 비만";
        } else if (result < 35) {
            level = "2단계 비만";
        }
  Wow wow= new Wow(
          name,result,level);

        request.setAttribute("wow", wow);




    }
}
