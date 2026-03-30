<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>JSP - Hello World</title>
    <link href="css/index.css" rel="stylesheet">
</head>
<body>
<div class="header"></div>
<a href="home">mz's place</a>
<div class="nav">
    <div><a href="a">A</a></div>
    <div><a href="">B</a></div>
    <div><a href="">C</a></div>
</div>
<div class="main">


    <jsp:include page="${contentPage}"></jsp:include>
</div>
<div class="footer"></div>
information

</body>
</html>