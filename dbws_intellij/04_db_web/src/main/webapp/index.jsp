<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
    <title>JSP - Hello World</title>
    <link rel="stylesheet" href="index.css">
</head>
<body>

<div class="add-res">
    <form action="">
        <input type="text" name="name">
        <input type="text" name="place">
        <input type="file" name="place">

        <button>Add</button>
    </form>
</div>


<hr>
    <div class="res-wrap">
<c:forEach items="${restaurants}" var="r">
    <div class="res-card">
        <div style="position: relative"> ${r.name} <img src="upload/${r.img}"><button style="position:absolute; top:0; right:0"></button> </div>
        <div> ${r.place} </div>
        <div> ${r.img} </div>
    </div>
    </div>
</c:forEach>


</body>
</html>