package com.board.jsp.view;

import java.sql.Date;

import com.board.jsp.vo.Board;

public class BoardDetailView extends Board {
	
	private String userName; // 게시글 작성자

	public String getUserName() {
		return this.userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
}
