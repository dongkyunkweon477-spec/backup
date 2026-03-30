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
				String id = request.getParameter("id");
				String pw = request.getParameter("pw");
				
	%>

<h1>ID : <%= id %></h1>
<h1>PW : <%= pw %></h1>
		<% if(id.equals("mz")){
			if(pw.equals("1004")){ %>
				<h1> 로그인 성공! </h1>
			<%} else {%>
				<h1> 비번오류! </h1>
			<%}
		} else { %>
<h1>존재하지 않는 회원입니다.</h1><%}
			%>

</body>
</html>