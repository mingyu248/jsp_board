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

import com.board.jsp.service.UserService;
import com.board.jsp.vo.User;
import com.mysql.cj.Session;

@WebServlet("/user/login")
public class UserLoginController extends HttpServlet {
	
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		HttpSession session = request.getSession(false); 
		
		if (session == null) {
		    System.out.println("세션 없음");
		    
		} else {
			System.out.println("@# 세션 저장 아이디 : " + session.getAttribute("USER_ID"));
		}
		
		System.out.println();
		
		request.getRequestDispatcher("/WEB-INF/jsp/user/login.jsp").forward(request, response);
	}
	
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String userLoginId  = request.getParameter("userLoginId");
		String userLoginPwd = request.getParameter("userLoginPwd");
		
		if (userLoginId  == null && userLoginId.equals("")
		 && userLoginPwd == null && userLoginPwd.equals("")) {
			
			response.sendRedirect("/user/login");
			return;
		}
		
		UserService userService = new UserService();
		
		boolean loginOk = userService.login(userLoginId, userLoginPwd);
		
		if (loginOk) {
			
			System.out.println("로그인 성공");
			
			HttpSession oldSession = request.getSession(false);
			
			if (oldSession != null) {
				oldSession.invalidate();
			}
			
			HttpSession session = request.getSession(true);
			
			session.setAttribute("USER_ID", userService.getUserId(userLoginId));
		} else {
			response.sendRedirect("/user/login");
			return;
		}
		
		response.sendRedirect("/board/list");
	}
	
}

