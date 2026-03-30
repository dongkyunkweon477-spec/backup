<%@ page import="com.yj.bmi.Wow" %>
<%@ page import="com.yj.bmi.Student" %><%--
  Created by IntelliJ IDEA.
  User: soldesk
  Date: 26. 3. 13.
  Time: 오전 10:50
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>결과</title>
</head>



        <body>


이름 : <%=request.getParameter("n")%> <br>
<%--중간 : <%=s.getMid()%> <br>--%>
<%--기말 : <%=s.getLast()%> <br>--%>
<%--평점 : <%=s.getAvg()%> <br>--%>
<%--등급 : <%=s.getGrade%> <br>--%>


<%--

            .jsp 파일에 자바를 쓰는 경우
            -값 읽으려구
            -조건문, 반복문
            -출력형식 때문에 String.format()

            EL (Expression Language)
            -값 읽을 때
            -연산자 사용가능
            -import 필요 없음
            -값이 없으면 넘어감.

            EL  - parameter 읽기 : ${param.이름}
                  attribute 읽기 : ${어트리뷰트 이름}
                - object 읽기 : ${이름.멤버변수}


                기본형[] or ArrayList<> : ${이름[인덱스]}
                객체[]                 : ${이름[인덱스].멤버변수}
--%>

        이름: ${param.n} <br>
        중간: ${param.m} <br>
        기말: ${student.last}} <br>
        평점: ${student.avg} <br>
        등급: ${student.grade} <br>


 a : ${a}
        b: ${b} <br>
        c: ${c[0]}, ${c[1]}, ${c[2]} <br>
        d: ${d[0]} ${d[1]} <br>
        {students[1].name} <br>

        {students[0].name} {students[0].grade}
        {students[2].name}{students[2].avg }{students[2].grade}<br>

</body>
</html>
