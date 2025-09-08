package com.board.jsp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.naming.InitialContext;
import javax.sql.DataSource;

import com.board.jsp.view.BoardDetailView;
import com.board.jsp.view.BoardListView;
import com.board.jsp.vo.User;

public class UserDao {
	
	// 데이터소스 생성
	private DataSource ds;
	
	// web.xml 의 설정 사용
	public UserDao() {
		try {
			InitialContext ctx = new InitialContext();
	        ds = (DataSource) ctx.lookup("java:comp/env/jdbc/d_board_jsp");
		} catch (Exception ex) {
			ex.printStackTrace();
		}
    }
	
	// 유저 추가 
	public int registUser(String userLoginId, String encryptedPwd, String userName) {
		
		System.out.println(userName);
		
		int result = 0;
		
		Connection con = null;
		
		String sql = "INSERT INTO t_user (user_login_id, user_login_pwd, user_name) "
				   + "VALUES (?, ?, ?)";
		
		try {
			con = ds.getConnection();
			con.setAutoCommit(false);
			
			PreparedStatement pst = con.prepareStatement(sql);
			pst.setString(1, userLoginId);
			pst.setString(2, encryptedPwd);
			pst.setString(3, userName);
			
			result = pst.executeUpdate();
			System.out.println("@#result : " + result);
			
			con.commit();
			
			pst.close();
			con.close();
			
		} catch (SQLException e) {
			
			if (con != null) {
				try {
					con.rollback();
				} catch (SQLException sqlEx) {
					sqlEx.printStackTrace();
					throw new RuntimeException(e);
				}
			}
			
			e.printStackTrace();
		}
		
		return result;
	}
	
	// 유저 정보
	public String getEncryptedPwd(String userLoginId) {
		
		String encryptedPwd = "";
		
		Connection con = null;
		
		String sql = "SELECT user_login_pwd FROM t_user WHERE user_login_id = ?";
		
		try {
			con = ds.getConnection();
			con.setAutoCommit(false);
			
			PreparedStatement pst = con.prepareStatement(sql);
			pst.setString(1, userLoginId);
			
			ResultSet rs= pst.executeQuery();
			
			if (rs.next()) {
				encryptedPwd = rs.getString("user_login_pwd");
			}
			
			con.commit();
			
			pst.close();
			con.close();
			rs.close();
			
		} catch (SQLException e) {
			
			if (con != null) {
				try {
					con.rollback();
				} catch (SQLException sqlEx) {
					sqlEx.printStackTrace();
					throw new RuntimeException(e);
				}
			}
			
			e.printStackTrace();
		}
		
		return encryptedPwd;
	}
	
	// 유저 아이디 얻기
	public int getUserId(String userLoginId) {
		
		int userId = 0;
		
		String sql = "SELECT user_id FROM t_user WHERE user_login_id = ?";
		
		try {
			Connection con = ds.getConnection();
			con.setAutoCommit(false);
			
			PreparedStatement pst = con.prepareStatement(sql);
			pst.setString(1, userLoginId);
			
			ResultSet rs= pst.executeQuery();
			
			if (rs.next()) {
				userId = rs.getInt("user_id");
			}
			
			pst.close();
			con.close();
			rs.close();
			
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		
		return userId;
	}

	public int idCount(String userLoginId) {
		
		int idCount = 0;
		
		String sql = "SELECT COUNT(user_id) id_count FROM t_user WHERE user_login_id = ?";
		
		try {
			Connection con = ds.getConnection();
			con.setAutoCommit(false);
			
			PreparedStatement pst = con.prepareStatement(sql);
			pst.setString(1, userLoginId);
			
			ResultSet rs = pst.executeQuery();
			
			if (rs.next()) {
				idCount = rs.getInt("id_count");
			}
			
			pst.close();
			con.close();
			rs.close();
			
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		
		return idCount;
	}
}
