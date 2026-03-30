<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>JSP - Hello World</title>
</head>
<body>
<form action="HomeController" >확인
    <div>
        관심사 리스트
    </div>
    <div>
        회원 이름 : <input type="text" name="name">
    </div>
    <div>
        나이 : <input type="text" name="age">
    </div>
    <div>성별 : <label><input type="radio" name="rd" value="male">남</label>
        성별 : <label><input type="radio" name="rd" value="female">여</label>
    </div>
    <div>
        <label><input type="checkbox" name="int" value="exc">운동</label>
        <label><input type="checkbox" name="int" value="cok">요리</label>
        <label><input type="checkbox" name="int" value="dev">개발</label>


    </div>


    <div>
        <button>확인</button>
    </div>

</form>
</body>
</html>