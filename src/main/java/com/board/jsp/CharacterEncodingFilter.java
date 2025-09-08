package com.board.jsp;

import java.io.IOException;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;

@WebFilter("/*")
public class CharacterEncodingFilter implements Filter {

	@Override
	public void doFilter(ServletRequest request
			            ,ServletResponse response
			            ,FilterChain chain) throws IOException, ServletException {
		
		// 클 -> 서, 문자 인코딩 방식 지정
		request.setCharacterEncoding("UTF-8");
		
		// 서 -> 클, 문자 인코딩 방식 지정
		response.setCharacterEncoding("UTF-8");
		// 서 -> 클, 클라이언트측 브라우저에서 어떤 방식으로 읽어야 할 지 지정
		response.setContentType("text/html; charset=UTF-8");
		
		chain.doFilter(request, response);
	}
}