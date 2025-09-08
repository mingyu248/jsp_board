package com.board.jsp.service;

import java.io.UnsupportedEncodingException;
import java.util.List;

import javax.naming.InitialContext;
import javax.naming.NamingException;

import com.board.jsp.dao.BoardDao;
import com.board.jsp.dao.UserDao;
import com.board.jsp.view.BoardDetailView;
import com.board.jsp.view.BoardListView;
import com.board.jsp.view.CommentListView;

public class BoardService {
	
	// 게시글 리스트 가져오기
	public List<BoardListView> getBoardList(String column, String search, String order, int page, int limit) {
		
		BoardDao boardDao = new BoardDao();
		
		List<BoardListView> boardList = boardDao.getBoardList(column, search, order, page, limit);
		
		return boardList;
	}
	
	// 게시글 총 갯수 가져오기
	public int getBoardCount(String column, String search) {
		
		BoardDao boardDao = new BoardDao();
		
		int boardCount = boardDao.getBoardCount(column, search);
		
		return boardCount;
	}
	
	// 게시글 상세 가져오기
	public BoardDetailView getBoardDetail(int boardId) {
		
		BoardDao boardDao = new BoardDao();
		
		BoardDetailView boardList = boardDao.getBoardDetail(boardId);
		
		return boardList;
	}
	
	// 게시글 작성
	public int registBoard(String boardTitle, String boardContent, int userId) {
		
		BoardDao boardDao = new BoardDao();
		
		int result = boardDao.registBoard(boardTitle, boardContent, userId);
		
		return result;
	}

	// 게시글 수정
	public int updateBoard(int boardId, String boardTitle, String boardContent) {
		
		BoardDao boardDao = new BoardDao();
		
		int result = boardDao.updateBoard(boardId, boardTitle, boardContent);
		
		return result;
	}

	// 게시글 삭제
	public int deleteBoard(int boardId) {
		
		BoardDao boardDao = new BoardDao();
		
		int result = boardDao.deleteBoard(boardId);
		
		return result;
	}

	// 게시글 조회수 증가
	public int increaseView(int boardId) {
		
		BoardDao boardDao = new BoardDao();
		
		int result = boardDao.increaseView(boardId);
		
		return result;
	}
}
