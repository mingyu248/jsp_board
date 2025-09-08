package com.board.jsp.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.board.jsp.service.BoardService;
import com.board.jsp.view.BoardListView;

@WebServlet("/board/list")
public class BoardListController extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String column_ = request.getParameter("column");
		String search_ = request.getParameter("search");
		String order_  = request.getParameter("order");
		String page_   = request.getParameter("page");
		String limit_  = request.getParameter("limit");
		
		String column = "board_title";
		String search = "";
		String order  = "DESC";
		int    page   = 1;
		int    limit  = 5;
		
		// 검색 컬럼 재가공
		if (column_ != null && !column_.equals("")) {
			
			if (column_.equals("board_title")) {
				column = "board_title";
				
			} else if (column_.equals("board_content")) {
				column = "board_content";
				
			} else {
				column = "board_title";
			}
		}
		
		if (search_ != null && !search_.equals("")) {
			search = search_;
		}
		
		// 정렬 값 재가공
		if (order_ != null && !order_.equals("")) {
			
			if (order_.equals("DESC")) {
				order = "DESC";
				
			} else if (order_.equals("ASC")) {
				order = "ASC";
				
			} else {
				order = "DESC";
			}
		}
		
		if (page_ != null && !page_.equals("")) {
			page = Integer.parseInt(page_);
		}
		
		if (limit_ != null && !limit_.equals("")) {
			
			limit = Integer.parseInt(limit_);
		}
		
		BoardService boardService = new BoardService();
		
		// 게시글 리스트 가져오기
		List<BoardListView> boardList = boardService.getBoardList(column, search, order, page, limit);
		
		// 게시글 갯수 가져오기
		int boardCount = boardService.getBoardCount(column, search);
		
		request.setAttribute("boardList", boardList);
		request.setAttribute("boardCount", boardCount);
		request.setAttribute("limit", limit);
		
		
		request.getRequestDispatcher("/WEB-INF/jsp/board/boardList.jsp").forward(request, response);
	}
}

