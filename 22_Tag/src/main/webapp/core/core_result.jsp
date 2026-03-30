<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<h1>당신의 나이는 ${age} 입니다.</h1>
<%--

    1. jsp 표준 액션태그 : include

    2. jstl (사제) : jstl.jar



    20살 이상 존대 / 반말
--%>
<c:if test="${age >= 20}">
    <h1>안녕하세요</h1>
</c:if>

<c:if test="${age < 20}">
    <h1>안녕</h1>
</c:if>
<%--<c:otherwise>asd</c:otherwise>--%>

<%--  if, else if, else --%>
<c:choose>
    <c:when test="${age > 20}">
        어서오세요~~
    </c:when>
    <c:when test="${age > 10}">
        어서와~~
    </c:when>
    <c:otherwise>
        안녀엉~~~
    </c:otherwise>
</c:choose>
<hr>

<c:forEach begin="1" end="3" step="2">
    <h1>ㅎㅅㅎ/</h1>
</c:forEach>
<%-- 역순은 안됨 step에 음수 x   /   다른방법을 써야됨 --%>
<c:forEach begin="1" end="${age}" var="aa" step="1">
    ${a}a
</c:forEach>
<hr>

<c:forEach items = "${ar}" var="aa">
    ${aa}
</c:forEach>

<c:forEach var="menu" items="${menus}">
    ${menu.name} / ${menu.price}
</c:forEach>

<div>
    <div class="item name">번호</div>
    <div class="item name">메뉴명</div>
    <div class="item price">가격</div>



</div>




<c:forEach items="${menus}" var="menu" varStatus="st">
    <div style="border:1px solid red; width:300px">
        <div class="item-row" style="display:flex">
            <div class="item index">${st.count}</div>
            <div class="item name">${menu.name}</div>
            <div class="item price">${menu.price}</div>
        </div>
    </div>
</c:forEach>

<hr>

<c:forEach var="1" begin="1" end="10" varStatus="st">
    <%-- 11-i --%>
    ${st.end + 1 - i }

</c:forEach>

<c:forEach var="i" begin="1" end="10">
    <c:set var="v" value="${11-i}"></c:set>
    <c:out value="${v}"></c:out>
</c:forEach>



</body>
</html>
