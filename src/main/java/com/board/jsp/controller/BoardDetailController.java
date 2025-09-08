package com.board.jsp.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.board.jsp.service.BoardService;
import com.board.jsp.service.CommentService;
import com.board.jsp.view.BoardDetailView;
import com.board.jsp.view.CommentListView;

@WebServlet("/board/detail")
public class BoardDetailController extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String boardId_ = request.getParameter("id");
		
		int boardId = -1;
		
		if (boardId_ != null && !boardId_.equals("")) {
			boardId = Integer.parseInt(boardId_);
			
		} else {
			response.sendRedirect("/board/list");
			return;
		}
		
		BoardService boardService = new BoardService();
		
		// 조회수 증가
		int result = boardService.increaseView(boardId);
		
		// 게시글 상세 가져오기
		BoardDetailView boardDetail = boardService.getBoardDetail(boardId);
		
		CommentService commentService = new CommentService();
		
		// 댓글 리스트 가져오기
		List<CommentListView> commentList = commentService.getCommentList(boardId);
		
		request.setAttribute("boardDetail", boardDetail);
		request.setAttribute("commentList", commentList);
		
		request.getRequestDispatcher("/WEB-INF/jsp/board/boardDetail.jsp").forward(request, response);
	}
}

