<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>변환 결과</title>
</head>
<body>

<%
String addr = request.getParameter("test");
double x = Integer.parseInt(request.getParameter("xx"));
double result = 0;
String color = "";
String dim1 = "";
String dim2 = "";


if (addr.equals("cm → inch")){
result = inch(x);	
color = "purple";
dim1 = "cm";
dim2 = "inch";}
if (addr.equals("m² → 평")){
	result = pyeong(x);
	color = "blue";
dim1 = "m²";
dim2 = "평";}

if (addr.equals("C → F")){
	result = f(x);
	color = "red";
dim1 = "C";
dim2 = "F";}

if (addr.equals("km/h → mi/h")){
	result = mi(x);	
	color = "green";
dim1 = "km/h";
dim2 = "mi/h";}


String r = String.format("%.1f",result);
String t = String.format("%.1f",x);

%>


<%! public double inch(double a){
	return a / 2.54;}
	public double pyeong(double a){
	return a * 3.306;}
	
	public double f(double a){
	return (a*1.8) + 32;}
		
	public double mi(double a){
	return a * 1.609;}
	%>	
	

<style>
/* 전체 페이지 스타일 */
body {
    font-family: Arial, sans-serif;
    background-color: <%= color %>;
    display: flex;
    justify-content: center;
    align-items: center;
    height: 100vh;
}

/* 결과 박스 스타일 */
.result-box {
    background-color: #ffffff;
    padding: 30px 40px;
    border-radius: 10px;
    box-shadow: 0 8px 20px rgba(0,0,0,0.2);
    text-align: center;
    width: 300px;
}

/* 제목 스타일 */
.result-box h1 {
    margin: 15px 0;
    font-size: 22px;
    color: #333;
}

/* 값 강조 */
.result-box .value {
    font-size: 28px;
    color: #4CAF50;
    font-weight: bold;
}

/* 화살표 스타일 */
.result-box .arrow {
    font-size: 30px;
    color: #999;
    margin: 10px 0;
}

/* 링크 버튼 스타일 */
.result-box a {
    display: inline-block;
    text-decoration: none;
    padding: 12px 25px;
    background-color: #4CAF50;
    color: white;
    border-radius: 5px;
    font-size: 16px;
    transition: background-color 0.3s ease;
}

.result-box a:hover {
    background-color: #45a049;
}
</style>
</head>
<body>

<div class="result-box">
    <h1>반환결과</h1>
    <h1 class="value"><%=t %><%=dim1 %></h1>
    <div class="arrow">↓</div>
    <h1 class="value"><%=r %><%=dim2 %></h1>
    <h1><a href="Test.html">다시 변환하기</a></h1>
</div>

</body>
</html>

</body>
</html>