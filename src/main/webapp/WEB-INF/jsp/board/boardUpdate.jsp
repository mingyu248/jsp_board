<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<link rel="stylesheet" href="/css/board.css">
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<a class="regist-text">게시글 수정</a>
	<div class="regist-div">
		<form action="/board/update" method="post">
			<input type=hidden name="boardId" value="${param.id}" />
			<label class="regist-label" for="title">제목</label>
			<input class="regist-input" type="text" id="title" name="boardTitle" value="${board.boardTitle}"/>
			<br>
			<label class="regist-label" for="content">내용</label>
			<textarea class="board-regist-input" type="content" id="content" name="boardContent" >${board.boardContent}</textarea>
			<br>
			<div class="regist-button">
				<input type="submit" value="수정"/>
				<button type="button" onclick="location.href='/board/detail?id=${param.id}'">취소</button>
			</div>
		</form>
	</div>
</body>
</html>