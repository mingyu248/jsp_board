package com.board.jsp.controller;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Base64;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.sql.DataSource;

import com.board.jsp.service.BoardService;
import com.board.jsp.service.UserService;
import com.board.jsp.view.BoardDetailView;
import com.board.jsp.view.BoardListView;
import com.board.jsp.vo.User;

@WebServlet("/board/update")
public class BoardUpdateController extends HttpServlet {
	
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String boardId_ = request.getParameter("id");
		
		if (boardId_ == null || boardId_.equals("")) {
			
			response.sendRedirect("/board/list");
			return;
		}
		
		int boardId = Integer.parseInt(boardId_);
		
		BoardService boardService = new BoardService();
		
		BoardDetailView board = boardService.getBoardDetail(boardId);
		
		request.setAttribute("board", board);
		
		request.getRequestDispatcher("/WEB-INF/jsp/board/boardUpdate.jsp").forward(request, response);
	}
	
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String boardId_     = request.getParameter("boardId");
		String boardTitle   = request.getParameter("boardTitle");
		String boardContent = request.getParameter("boardContent");
		
		if (boardId_     == null && boardId_.equals("")
		 && boardTitle   == null && boardTitle.equals("")
		 && boardContent == null && boardContent.equals("")) {
			
			response.sendRedirect("/board/list");
			return;
		}
		
		int boardId = Integer.parseInt(boardId_);
		
		HttpSession session = request.getSession(true);
		
		// 로그인 체크
		if (session == null || session.getAttribute("USER_ID") == null) {
			
			response.sendRedirect("/plzLogin.jsp");
			return;
		}
		
		BoardService boardService = new BoardService();
		
		// 작성자 일치 체크
		if (boardService.getBoardDetail(boardId).getUserId() != (int)session.getAttribute("USER_ID")) {
			
			response.sendRedirect("/err.jsp");
			return;
		}
		
		int result = boardService.updateBoard(boardId, boardTitle, boardContent);
		
		response.sendRedirect("/board/detail?id=" + boardId);
	}
	
}

