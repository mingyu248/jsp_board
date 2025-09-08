<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<link rel="stylesheet" href="/css/board.css">
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<div class="button-div">
		<button type="button" onclick="location.href='/board/list'">게시글 목록</button>
		<c:if test="${boardDetail.userId == sessionScope.USER_ID}">
			<button type="button" onclick="location.href='/board/update?id=${boardDetail.boardId}'">수정</button>
			<form class="delete-div" action="/board/delete" method="post">
		    	<input type="hidden" name="boardId" value="${boardDetail.boardId}">
		    	<button type="submit">삭제</button>
			</form>
		</c:if>
	</div>
	<div>
		<div class="title-div">
			<a class="title">${boardDetail.boardTitle}</a>
			<a class="writer">작성자 : ${boardDetail.userName}</a>
			<a class="view">조회수 : ${boardDetail.boardView}</a>
			<a class="regdate">작성일 : ${boardDetail.boardRegdate}</a>
		</div>
		<div class="content-div">
			<a>${boardDetail.boardContent}</a>
		</div>
	</div>
	
	<div class="center">
		<h2>댓글</h2>
	</div>
	
	<div class="comment-div">
	
		<form action="/comment/regist" method="post">
			<input type="hidden" name="boardId" value="${boardDetail.boardId}"/>
			<input class="comment-input" type="text" name="cmtContent"/>
			<input class="comment-button" type="submit" value="등록"/>
		</form>
	</div>
	<div class="comment-div">
		<ul class="comment-ul">
			<c:forEach var="comment" items="${commentList}">
			<li class="comment-li">
				<a class="comment-writer">${comment.userName}</a>
				<a class="comment-content">${comment.cmtContent}</a>
	 			<a class="comment-regdate">
	 				<c:if test="${comment.userId == sessionScope.USER_ID}">
			 			<button type="button" onclick="location.href='/comment/update?id=${comment.cmtId}'">수정</button>
			 			<form class="delete-div" action="/comment/delete" method="post">
					    	<input type="hidden" name="cmtId" value="${comment.cmtId}">
					    	<input type="hidden" name="boardId" value="${boardDetail.boardId}">
					    	<button type="submit">삭제</button>
						</form>
		 			</c:if>
		 			${comment.cmtRegdate}
	 			</a>
			</li>
			</c:forEach>
		</ul>
	</div>
	
</body>
</html>