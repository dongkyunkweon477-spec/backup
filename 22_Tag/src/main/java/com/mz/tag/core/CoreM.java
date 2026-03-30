package com.mz.tag.core;

import javax.servlet.http.HttpServletRequest;
import java.time.LocalDate;
import java.util.ArrayList;

public class CoreM {
    public static void work(HttpServletRequest request) {
        // 1. 값 받기
        int year = Integer.parseInt(request.getParameter("y"));
        System.out.println(year);

        int curYear = LocalDate.now().getYear();
        int age = curYear - year + 1;
        request.setAttribute("age", age);


        int[] ar = {1,2,3,4,5};
        request.setAttribute("ar", ar);

        ArrayList<Menu> menus = new ArrayList<>();

        request.setAttribute("ar",ar);

        menus.add(new Menu("휠렛세트", 7500));
        menus.add(new Menu("짜장면", 6800));
        menus.add(new Menu("탕수육", 7200));
        menus.add(new Menu("밥", 7100));
        menus.add(new Menu("짜장밥", 7600));

        request.setAttribute("menus", menus);

    }
}
