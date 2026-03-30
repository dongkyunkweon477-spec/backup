<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%
String addr = request.getParameter("addr");

String result = "";

if (addr.equals("서울")){
	result="서울";
}
if (addr.equals("경주")){
	result="경주";
}
if (addr.equals("부산")){
	result="부산";
}
%>


<h1>당신이 사는 곳은 <%=result %> 입니다.</h1>



</body>
</html>