package com.board.jsp.vo;

import java.sql.Date;

public class User {
	
	private int    userId;       // 유저 고유번호
	private String userLoginId;  // 유저 로그인 아이디
	private String userLoginPwd; // 유저 로그인 패스워드
	private String userName;     // 유저 이름
	private Date userRegdate;  // 유저 등록일
	
	public int getUserId() {
		return this.userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	public String getUserLoginId() {
		return this.userLoginId;
	}
	public void setUserLoginId(String userLoginId) {
		this.userLoginId = userLoginId;
	}
	public String getUserLoginPwd() {
		return this.userLoginPwd;
	}
	public void setUserLoginPwd(String userLoginPwd) {
		this.userLoginPwd = userLoginPwd;
	}
	public String getUserName() {
		return this.userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public Date getUserRegdate() {
		return this.userRegdate;
	}
	public void setUserRegdate(Date userRegdate) {
		this.userRegdate = userRegdate;
	}
	
	@Override
	public String toString() {
		return "User [userId=" + userId + ", userLoginId=" + userLoginId + ", userLoginPwd=" + userLoginPwd
				+ ", userName=" + userName + ", userRegdate=" + userRegdate + "]";
	}
}
