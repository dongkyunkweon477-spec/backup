<%@ page import="com.yj.bmi.Wow" %><%--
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


<%
    Wow wow = (Wow) request.getAttribute("wow");
%>


<div>
     <%=wow.getName()%> 님의 BMI는 <%=wow.getResult()%>이고, <%=wow.getLevel()%>입니다<br>

</div>

</body>
</html>
