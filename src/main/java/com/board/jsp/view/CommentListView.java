package com.board.jsp.view;

import java.sql.Date;

import com.board.jsp.vo.Board;
import com.board.jsp.vo.Comment;

public class CommentListView extends Comment {
	
	private String userName; // 댓글 작성자

	public String getUserName() {
		return this.userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
}
