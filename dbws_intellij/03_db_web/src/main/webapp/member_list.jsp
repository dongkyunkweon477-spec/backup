
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %><html>
<head>
    <title>Title</title>
</head>
<script>
    function deleteMember(nooo){
       let ok = confirm("Are you sure you want to delete this member?");
       if(ok){
           location.href='del?num'+nooo;
       }
    }
    function updateMemberName(nnn, naame) {
        let name = prompt('edit',naame)
       if(name != null && name != ""){
        location.href = 'update?num='+nnn+'&name='+name;
         }

    }

</script>
<body>
<c:forEach var="m" items="${members}">
  <div class = "member-row">
    <div> <span onclick="updateMemberName('${m.id}','${m.name}')">${m.name}</span> </div>
    <div> ${m.age} </div>
    <div><button onclick="deleteMember(${m.id})">del</button></div>
    </div>
</c:forEach>





</body>
</html>
