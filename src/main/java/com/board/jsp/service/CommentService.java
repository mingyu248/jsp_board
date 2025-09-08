package com.board.jsp.service;

import java.util.List;

import com.board.jsp.dao.BoardDao;
import com.board.jsp.dao.CommentDao;
import com.board.jsp.view.BoardDetailView;
import com.board.jsp.view.BoardListView;
import com.board.jsp.view.CommentListView;

public class CommentService {
	
	// 댓글 리스트 가져오기
	public List<CommentListView> getCommentList(int boardId) {
		
		CommentDao commentDao = new CommentDao();
		
		List<CommentListView> commentList = commentDao.getCommentList(boardId);
		
		return commentList;
	}

	// 댓글 작성
	public int registComment(String cmtContent, int boardId, int userId) {
		
		CommentDao commentDao = new CommentDao();
		
		int result = commentDao.registComment(cmtContent, boardId, userId);
		
		return result;
	}

	// 댓글 삭제
	public int deleteComment(int cmtId, int userId) {
		
		CommentDao commentDao = new CommentDao();
		
		int result = commentDao.deleteComment(cmtId, userId);
		
		return result;
	}

	
}
