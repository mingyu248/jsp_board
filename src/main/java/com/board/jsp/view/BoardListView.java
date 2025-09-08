package com.board.jsp.view;

import java.sql.Date;

import com.board.jsp.vo.Board;

public class BoardListView extends Board {
	
	private int cmtCount;    // 댓글 수
	private String userName; // 게시글 작성자

	public int getCmtCount() {
		return this.cmtCount;
	}
	public void setCmtCount(int cmtCount) {
		this.cmtCount = cmtCount;
	}
	public String getUserName() {
		return this.userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
}
