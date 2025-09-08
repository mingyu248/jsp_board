package com.board.jsp.vo;

import java.sql.Date;

public class Board {
	
	private int    boardId;      // 게시글 고유번호
	private String boardTitle;   // 게시글 제목
	private String boardContent; // 게시글 내용
	private int    boardView;    // 게시글 조회수
	private Date   boardRegdate; // 게시글 작성일
	private int    UserId;       // 게시글 작성자 고유번호
	
	public int getBoardId() {
		return boardId;
	}
	public void setBoardId(int boardId) {
		this.boardId = boardId;
	}
	public String getBoardTitle() {
		return this.boardTitle;
	}
	public void setBoardTitle(String boardTitle) {
		this.boardTitle = boardTitle;
	}
	public String getBoardContent() {
		return this.boardContent;
	}
	public void setBoardContent(String boardContent) {
		this.boardContent = boardContent;
	}
	public int getBoardView() {
		return this.boardView;
	}
	public void setBoardView(int boardView) {
		this.boardView = boardView;
	}
	public Date getBoardRegdate() {
		return this.boardRegdate;
	}
	public void setBoardRegdate(Date boardRegdate) {
		this.boardRegdate = boardRegdate;
	}
	public int getUserId() {
		return this.UserId;
	}
	public void setUserId(int userId) {
		UserId = userId;
	}
	
	@Override
	public String toString() {
		return "Board [boardId=" + boardId + ", boardTitle=" + boardTitle + ", boardContent=" + boardContent
				+ ", boardView=" + boardView + ", boardRegdate=" + boardRegdate + ", UserId=" + UserId + "]";
	}
}
