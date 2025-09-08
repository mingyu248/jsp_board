package com.board.jsp.vo;

import java.sql.Date;

public class Comment {
	
	public int    cmtId;      // 댓글 고유번호
	public String cmtContent; // 댓글 내용
	public Date   cmtRegdate; // 댓글 작성일
	public int    boardId;    // 댓글 대상 게시글 고유번호
	public int    userId;     // 댓글 작성자 고유번호
	
	public int getCmtId() {
		return this.cmtId;
	}
	public void setCmtId(int cmtId) {
		this.cmtId = cmtId;
	}
	public String getCmtContent() {
		return this.cmtContent;
	}
	public void setCmtContent(String cmtContent) {
		this.cmtContent = cmtContent;
	}
	public Date getCmtRegdate() {
		return this.cmtRegdate;
	}
	public void setCmtRegdate(Date cmtRegdate) {
		this.cmtRegdate = cmtRegdate;
	}
	public int getBoardId() {
		return this.boardId;
	}
	public void setBoardId(int boardId) {
		this.boardId = boardId;
	}
	public int getUserId() {
		return this.userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	
	@Override
	public String toString() {
		return "comment [cmtId=" + cmtId + ", cmtContent=" + cmtContent + ", cmtRegdate=" + cmtRegdate + ", boardId="
				+ boardId + ", userId=" + userId + "]";
	}
}
