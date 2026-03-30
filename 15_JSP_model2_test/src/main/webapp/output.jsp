<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.dk._5_jsp_model2_test.Bean" %>

<html>
<head>
    <title>Title</title>
</head>
<body>
<%
    Bean bb = (Bean) request.getAttribute("bean");
%>

<%= bb.getAge()%><%=bb.getAge()%><%=bb.getGender()%><%=bb.getInterest2()%>



</body>
</html>
