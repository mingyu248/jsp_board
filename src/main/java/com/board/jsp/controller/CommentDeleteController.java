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
import com.board.jsp.service.CommentService;
import com.board.jsp.service.UserService;
import com.board.jsp.vo.User;

@WebServlet("/comment/delete")
public class CommentDeleteController extends HttpServlet {
	
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		HttpSession session = request.getSession(false);
		
		if (session == null || session.getAttribute("USER_ID") == null) {
			
			request.getRequestDispatcher("/WEB-INF/jsp/plzLogin.jsp").forward(request, response);
			return;
		}
		
		String cmtId_  = request.getParameter("cmtId");
		String boardId = request.getParameter("boardId");
		
		if (cmtId_ == null || cmtId_.equals("") || boardId == null || boardId.equals("")) {
			
			response.sendRedirect("/err.jsp");
			return;
		}
		
		int cmtId = Integer.parseInt(cmtId_);
		
		CommentService commentService = new CommentService();
		
		int result = commentService.deleteComment(cmtId, (int)session.getAttribute("USER_ID"));
		
		response.sendRedirect("/board/detail?id=" + boardId);
	}
	
}

