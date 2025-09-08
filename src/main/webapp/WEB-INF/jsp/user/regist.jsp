<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<link rel="stylesheet" href="/css/board.css">
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<a class="regist-text">회원가입</a>
	<div class="regist-div">
		<form action="/user/regist" method="post">
			<label class="regist-label" for="id">아이디</label>
			<input class="regist-input" type="text" id="id" name="userLoginId"/>
			<br>
			<label class="regist-label" for="pwd">비밀번호</label>
			<input class="regist-input" type="password" id="pwd" name="userLoginPwd"/>
			<br>
			<label class="regist-label" for="name">이름</label>
			<input class="regist-input" type="text" id="name" name="userName"/>
			<br>
			<div class="regist-button">
				<input type="submit" value="가입"/>
				<button type="button" onclick="location.href='/board/list'">취소</button>
			</div>
		</form>
	</div>
</body>
</html>