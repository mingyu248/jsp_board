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
import com.board.jsp.view.CommentListView;

public class CommentDao {
	
	// 데이터소스 생성
	private DataSource ds;
	
	// web.xml 의 설정 사용
	public CommentDao() {
		try {
			InitialContext ctx = new InitialContext();
	        ds = (DataSource) ctx.lookup("java:comp/env/jdbc/d_board_jsp");
		} catch (Exception ex) {
			ex.printStackTrace();
		}
    }
	
	// 댓글 리스트 가져오기
	public List<CommentListView> getCommentList(int boardId) {
		
		List<CommentListView> commentList = new ArrayList<>();
		
		String sql =  "SELECT C_01.cmt_id, "
					+ "       C_01.cmt_content, "
					+ "       C_01.cmt_regdate, "
					+ "       C_01.user_id, "
					+ "       U_01.user_name "
					+ "FROM t_comment C_01 "
					+ "INNER JOIN t_user U_01 "
					+ "        ON C_01.user_id = U_01.user_id "
					+ "WHERE C_01.board_id = ? "
					+ "ORDER BY C_01.cmt_id DESC" ;
		
		try {
			Connection con = ds.getConnection();
			PreparedStatement pst = con.prepareStatement(sql);
			
			pst.setInt(1, boardId);
			
			ResultSet rs  = pst.executeQuery();
			
			while (rs.next()) {
				CommentListView comment = new CommentListView();
				
				comment.setCmtId(rs.getInt("cmt_id"));
				comment.setCmtContent(rs.getString("cmt_content"));
				comment.setCmtRegdate(rs.getDate("cmt_regdate"));
				comment.setUserId(rs.getInt("user_id"));
				comment.setUserName(rs.getString("user_name"));

				commentList.add(comment);
			}
			
			rs.close();
			pst.close();
			con.close();
			
		} catch (SQLException sqlex) {
			
			sqlex.printStackTrace();
		}
		
		System.out.println("@# " + commentList);
		
		return commentList;
	}

	// 댓글 작성
	public int registComment(String cmtContent, int boardId, int userId) {
		
		int result = 0;
		
		Connection con = null;
		
		String sql = "INSERT INTO t_comment (cmt_content, board_id, user_id) "
				   + "VALUES (?, ?, ?)";
		
		try {
			con = ds.getConnection();
			con.setAutoCommit(false);
			
			PreparedStatement pst = con.prepareStatement(sql);
			pst.setString(1, cmtContent);
			pst.setInt(2, boardId);
			pst.setInt(3, userId);
			
			result = pst.executeUpdate();
			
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

	// 댓글 삭제
	public int deleteComment(int cmtId, int userId) {
		int result = 0;
		
		Connection con = null;
		
		String sql =  "DELETE FROM t_comment "
					+ "WHERE cmt_id=? "
					+ "  AND user_id=?" ;
		
		try {
			con = ds.getConnection();
			con.setAutoCommit(false);
			
			PreparedStatement pst = con.prepareStatement(sql);
			pst.setInt(1, cmtId);
			pst.setInt(2, userId);
			
			result = pst.executeUpdate();
			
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
}
