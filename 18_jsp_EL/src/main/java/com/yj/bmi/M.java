package com.yj.bmi;

import javax.servlet.http.HttpServletRequest;
import java.util.ArrayList;

public class M {


    public static void calc(HttpServletRequest request) {


      Student student = new Student();
      Student.setName(name);
      Student.setMid(mid);
      Student.setLast(last);
      Student.setGrade(grade);
      Student.setAvg(avg);

        System.out.println(student);
        request.setAttribute("student", student);

        request.setAttribute("a","asdasd");
        request.setAttribute("b",12);

        int[] ar = {3,6,9};
        request.setAttribute("c",ar);

        Student[] ss = new Student[2];
        ss[0] = student;
        Student s1 = new Student();
        s1.setName("s1");
        s1.setMid(90);
        s1.setLast(90);
        s1.setAvg(90);
        s1.setGrade("A");
        ss[1] = s1;

        request.setAttribute("d",ss);

        ArrayList<Student> students = new ArrayList<>();
        students.add(student);
        students.add(ss[0]);
        students.add(ss[1]);
        students.add(new Student("s2",60,70,65,"B"));
        request.setAttribute("e",students);

    }






    }
}
