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

import com.board.jsp.service.CommentService;
import com.board.jsp.service.UserService;
import com.board.jsp.vo.User;

@WebServlet("/comment/regist")
public class CommentRegistController extends HttpServlet {
	
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String cmtContent = request.getParameter("cmtContent");
		String boardId_   = request.getParameter("boardId");
		
		if (cmtContent == null || cmtContent.equals("") || boardId_ == null || boardId_.equals("")) {
			
			response.sendRedirect("/err.jsp");
			return;
		}
		
		int boardId = Integer.parseInt(boardId_);
		
		CommentService commentService = new CommentService();
		
		HttpSession session = request.getSession(false);
		
		if (session == null || session.getAttribute("USER_ID") == null) {
			request.getRequestDispatcher("/WEB-INF/jsp/plzLogin.jsp").forward(request, response);
			return;
		}
		
		int result = commentService.registComment(cmtContent, boardId, (int)session.getAttribute("USER_ID"));
		
		response.sendRedirect("/board/detail?id=" + boardId);
	}
	
}

