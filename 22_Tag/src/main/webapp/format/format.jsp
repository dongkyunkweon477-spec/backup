<%--
  Created by IntelliJ IDEA.
  User: soldesk
  Date: 2026-03-17
  Time: 오전 11:44
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html>
<head>
    <title>Title</title>
</head>
<body>

<h1>format jsp 영역~~</h1>

${a}
<hr>
<fmt:formatNumber value="${a}"></fmt:formatNumber>
<fmt:formatNumber value="${a}" type="currency" currencySymbol="$"></fmt:formatNumber>
<hr>
<fmt:formatNumber value="${b}"/>
<hr>
<fmt:formatNumber value="${b}" type="percent"/>
<hr>
<fmt:formatNumber value="${b}" pattern="0.00000"/>
<hr>
<fmt:formatNumber value="${b}" pattern="#.#####"/>
<hr>
<fmt:formatNumber value="${b}" pattern="0,00.00"/>
<hr>
<fmt:formatNumber value="${b}" pattern="#,##.##"/>
<hr>
<fmt:formatNumber value="${b}" pattern="#,##.00"/>
<hr>
${d}
<hr>
<fmt:formatDate value="${d}"/>

<hr>
<fmt:formatDate value="${d}" type="date" dateStyle="short"/>
<hr>
<fmt:formatDate value="${d}" type="date" dateStyle="long"/>
<hr>
<fmt:formatDate value="${d}" type="time" timeStyle="long"/>
<hr>
<fmt:formatDate value="${d}" type="time" timeStyle="short"/>
<hr>
<fmt:formatDate value="${d}" type="both" dateStyle="short" timeStyle="long"/>
<fmt:formatDate value="${d}" type="both" dateStyle="long" timeStyle="short"/>
<hr>
<fmt:formatDate value="${d}" pattern="yyyy-MM-dd / hh:mm"/>

<c:forEach items="${snacks}" var="menu" varStatus="st">
    <div style="border:1px solid red; width:300px">
        <div class="item-row" style="display:flex">
            <div class="item index">${st.count}</div>
            <div class="item name"></div>
            <div class="item price"><fmt:formatNumber value="${menu.name}" type="currency" pattern="0,000.00"/>${menu.price}</div>
        </div>
    </div>
</c:forEach>

</body>
</html>
