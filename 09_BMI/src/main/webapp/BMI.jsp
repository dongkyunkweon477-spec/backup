<%@page import="com.oreilly.servlet.multipart.DefaultFileRenamePolicy"%>
<%@page import="com.oreilly.servlet.MultipartRequest"%>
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

String path = request.getServletContext().getRealPath("uploadFile");
System.out.println(path);

MultipartRequest mr = new MultipartRequest(request, path, 1024 * 1024 * 20, "utf-8", new DefaultFileRenamePolicy());

String name =mr.getParameter("name");
double w = Double.parseDouble(mr.getParameter("weight"));
double h = Double.parseDouble(mr.getParameter("height"));
String imgF = mr.getFilesystemName("imgFile");
double bmi = 10000 * w / h / h;
String result = "";

if (bmi<18.5) {
     result = "저체중";}
else if (bmi<22.9) {
	result = "정상";
}
else if (bmi<24.9) {
	result = "비만 전 단계";
}
else if (bmi<29.9) {
	result = "비만 1 단계";
}
else if (bmi<34.9) {
	result = "비만 2 단계";
}
else  {
	result = "비만 3 단계";
}
%>



<style>

body{
    background-color:#f2f2f2;
    font-family: Arial, sans-serif;
    text-align:center;
    margin-top:100px;
}

.result-box{
    width:350px;
    margin:auto;
    padding:30px;
    background:white;
    border-radius:10px;
    box-shadow:0 0 10px rgba(0,0,0,0.1);
    font-size:18px;
}

button{
    margin-top:20px;
    padding:10px 20px;
    font-size:16px;
    background-color:#4CAF50;
    color:white;
    border:none;
    border-radius:5px;
    cursor:pointer;
}

button:hover{
    background-color:#45a049;
}

</style>





<div class="result-box">

name <%=name %><br><br>

height <%=h %>(cm)<br><br>

weight <%=w %>(kg)<br><br>

bmi <%=bmi %><br><br>

결과 <%=result %><br><br>
<img id = "img" style="width: 200px" src="uploadFile/<%=imgF %>">

<a href="NewFile.html"><button>다시하기</button></a>

</div>




</body>
