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
import javax.sql.DataSource;

import com.board.jsp.service.UserService;
import com.board.jsp.vo.User;

@WebServlet("/user/regist")
public class UserRegistController extends HttpServlet {
	

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		request.getRequestDispatcher("/WEB-INF/jsp/user/regist.jsp").forward(request, response);
	}
	
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String userLoginId  = request.getParameter("userLoginId");
		String userLoginPwd = request.getParameter("userLoginPwd");
		String userName     = request.getParameter("userName");
		
		System.out.println("@#1 " + userName);
		
		if (userLoginId  == null || userLoginId.equals("")
		 || userLoginPwd == null || userLoginPwd.equals("")
		 || userName     == null || userName.equals("")) {
			
			response.sendRedirect("/user/regist");
			return;
		}
		
		UserService userService = new UserService();
		
		int result = userService.registUser(userLoginId, userLoginPwd, userName);
		
		response.sendRedirect("/board/list");
	}
	
}

