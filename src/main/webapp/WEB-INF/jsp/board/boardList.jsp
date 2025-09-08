<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<link rel="stylesheet" href="/css/board.css">
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<c:if test="${sessionScope.USER_ID != null}">
		<a class="right" >user : ${sessionScope.USER_ID}</a>
	</c:if>
	<c:if test="${sessionScope.USER_ID == null}">
		<a class="right" href="/user/login">로그인</a>
	</c:if>
	<c:if test="${sessionScope.USER_ID != null}">
		<a class="right" href="/user/logout">로그아웃</a>
	</c:if>
	<a class="right" href="/user/regist">회원가입</a>

	<div class="search-div">
		<form>
			<select name="column">
				<option ${param.column == "board_title"  ? "selected" : ""} value="board_title">제목</option>
				<option ${param.column == "board_content" ? "selected" : ""} value="board_content">내용</option>
			</select>
			<input class="search-input" type="text" name="search" value="${param.search}"/>
			<input type="submit" value="검색"/>
		</form>
	</div>

	<div class="btn1-div">
		<button type="button" onclick="location.href='/board/regist'" >글쓰기</button>
	</div>
	<table>
		<tr>
			<th>번호</th>
			<th>제목</th>
			<th>작성자</th>
			<th>작성일</th>
			<th>조회수</th>
			<th>댓글수</th>
		</tr>
		
		<c:forEach var="board" items="${boardList}">
		<tr>
			<td>${board.boardId}</td>
			<td><a href="/board/detail?id=${board.boardId}">${board.boardTitle}</a></td>
 			<td>${board.userName}</td>
			<td>${board.boardRegdate}</td>
			<td>${board.boardView}</td>
			<td>${board.cmtCount}</td>
		</tr>
		</c:forEach>
	</table>
	
	<div class="pagination">
		<c:set var="page" value="${empty param.page ? 1 : param.page}"/>
		<c:set var="startNum" value="${page - (page - 1) % 5}"/>
		<c:set var="lastPage" value="${fn:substringBefore(Math.ceil(boardCount / limit), '.')}"/>
		<c:set var="lastNext" value="${lastPage - (lastPage - 1) % 5 }"/>

		<!-- 페이지번호 -->
		<ul class="paging-ul">
		
			<!-- 이전 버튼 -->
			
			<c:if test="${page > 5}">
				<li>
					<a class="deco-none" href="/board/list?column=${param.column}&search=${param.search}&order=${param.order}&page=${startNum - 1}&limit=${limit}">이전</a>
				</li>
			</c:if>
			
			
			<c:forEach var="i" begin="0" end="4">
				<c:if test="${startNum + i <= lastPage}">
					<c:set var="style" value="" />
					<c:if test="${page == startNum + i}">
						<c:set var="style" value="font-weight: bold; color: red" />
					</c:if>
					<li class="paging-li"><a class="deco-none" href="/board/list?column=${param.column}&search=${param.search}&order=${param.order}&page=${startNum + i}&limit=${limit}" style="${style}">${startNum + i}</a></li>
				</c:if>
			</c:forEach>
			
			<!-- 다음 버튼 -->
			<c:if test="${page < lastNext}">
				<li>
					<a class="deco-none" href="/board/list?column=${param.column}&search=${param.search}&order=${param.order}&page=${startNum + 5}&limit=${limit}">다음</a>
				</li>
			</c:if>
		</ul>
	</div>
	
	<!-- 현재 페이지/전체 페이지 -->
	<div class="page-info">
		<span>${empty param.page ? 1 : param.page} / ${lastPage}</span>
	</div>
</body>
</html>