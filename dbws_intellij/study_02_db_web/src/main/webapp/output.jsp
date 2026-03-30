<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html>
<head>
  <title>회원 목록</title>
</head>
<script>

function updateMemberName(nnn, naame) {
let name = prompt('edit',naame)
if(name != null && name != ""){
location.href = 'MemberC?num='+nnn+'&name='+name;
}}
</script>
<%--edit:메시지, naame: 기본값
    location.href -> URL 이동 (GET 요청)
    root 값에 /update?num=nnn&name=name을 추가한 url 이 된다.--%>


<body>

<h2>회원 리스트</h2>

<table border="1">
  <tr>
    <th>번호</th>
    <th>이름</th>
    <th>나이</th>
  </tr>

  <c:forEach var="m" items="${members}">
    <tr>
      <td>${m.no}</td>
      <td>  <span onclick="updateMemberName('${m.no}','${m.name}')">${m.name}</span>
          </td>
      <td>${m.age}</td>
      <!-- 삭제 버튼 추가 -->
      <td>
        <form action="MemberC" method="post" style="display:inline;">
          <input type="hidden" name="action" value="delete">
          <input type="hidden" name="num" value="${m.no}">
          <input type="submit" value="삭제">
        </form>
      </td>
    </tr>
  </c:forEach>
</table>

</body>

</html>