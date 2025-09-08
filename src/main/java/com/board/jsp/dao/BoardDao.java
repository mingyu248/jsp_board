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

public class BoardDao {
	
	// 데이터소스 생성
	private DataSource ds;
	
	// web.xml 의 설정 사용
	public BoardDao() {
		try {
			InitialContext ctx = new InitialContext();
	        ds = (DataSource) ctx.lookup("java:comp/env/jdbc/d_board_jsp");
		} catch (Exception ex) {
			ex.printStackTrace();
		}
    }
	
	// 게시글 리스트 가져오기
	public List<BoardListView> getBoardList(String column, String search, String order, int page, int limit) {
		
		List<BoardListView> boardList = new ArrayList<>();
		
		String sql =  "SELECT B_01.board_id, "
					+ "       B_01.board_title, "
					+ "       B_01.board_view, "
					+ "       B_01.board_regdate, "
					+ "       B_01.user_id, "
					+ "       U_01.user_name, "
					+ "       COUNT(C_01.user_id) cmt_count "
					+ "FROM (SELECT board_id, "
					+ "             board_title, "
					+ "             board_view, "
					+ "             board_regdate, "
					+ "             user_id "
					+ "      FROM t_board "
					+ "      WHERE " + column + " LIKE ? "
					+ "      ORDER BY board_id " + order + " "
					+ "      LIMIT ? OFFSET ?) B_01 "
					+ "LEFT JOIN t_comment C_01 "
					+ "       ON B_01.board_id = C_01.board_id "
					+ "INNER JOIN t_user U_01 "
					+ "        ON B_01.user_id = U_01.user_id "
					+ "GROUP BY B_01.board_id, B_01.board_title, B_01.board_view, B_01.board_regdate, B_01.user_id "
					+ "ORDER BY B_01.board_id " + order;
		
		try {
			Connection con = ds.getConnection();
			PreparedStatement pst = con.prepareStatement(sql);
			
			pst.setString(1, "%" + search + "%");
			pst.setInt(2, limit);
			pst.setInt(3, limit * (page - 1));
			
			ResultSet rs  = pst.executeQuery();
			
			while (rs.next()) {
				BoardListView board = new BoardListView();
				
				board.setBoardId(rs.getInt("board_id"));
				board.setBoardTitle(rs.getString("board_title"));
				//board.setBoardContent(rs.getString("board_content"));
				board.setBoardView(rs.getInt("board_view"));
				board.setBoardRegdate(rs.getDate("board_regdate"));
				board.setUserId(rs.getInt("user_id"));
				board.setUserName(rs.getString("user_name"));
				board.setCmtCount(rs.getInt("cmt_count"));

				boardList.add(board);
			}
			
			rs.close();
			pst.close();
			con.close();
			
		} catch (SQLException sqlex) {
			
			sqlex.printStackTrace();
		}
		
		System.out.println(boardList);
		
		return boardList;
	}
	
	// 게시글 갯수 가져오기
	public int getBoardCount(String column, String search) {
		
		int boardCount = 0;
		
		String sql =  "SELECT COUNT(*) board_count "
					+ "FROM t_board "
					+ "WHERE " + column + " LIKE ? ";
		
		try {
			Connection con = ds.getConnection();
			PreparedStatement pst = con.prepareStatement(sql);
			
			pst.setString(1, "%" + search + "%");
			
			ResultSet rs  = pst.executeQuery();
			
			if (rs.next()) {
				boardCount = rs.getInt("board_count");
			}
			
			rs.close();
			pst.close();
			con.close();
			
		} catch (SQLException sqlex) {
			
			sqlex.printStackTrace();
		}
		
		System.out.println(boardCount);
		
		return boardCount;
	}
	
	// 게시글 상세 가져오기
	public BoardDetailView getBoardDetail(int boardId) {
		
		System.out.println(boardId);
		
		BoardDetailView boardDetail = new BoardDetailView();
		
		String sql =  "SELECT B_01.board_id, "
					+ "       B_01.board_title, "
					+ "       B_01.board_content, "
					+ "       B_01.board_view, "
					+ "       B_01.board_regdate, "
					+ "       B_01.user_id, "
					+ "       U_01.user_name "
					+ "FROM t_board B_01 "
					+ "INNER JOIN t_user U_01 "
					+ "        ON B_01.user_id = U_01.user_id "
					+ "WHERE B_01.board_id = ? ";
		
		try {
			Connection con = ds.getConnection();
			PreparedStatement pst = con.prepareStatement(sql);
			
			pst.setInt(1, boardId);
			
			ResultSet rs = pst.executeQuery();
			
			while (rs.next()) {
				
				boardDetail.setBoardId(rs.getInt("board_id"));
				boardDetail.setBoardTitle(rs.getString("board_title"));
				boardDetail.setBoardContent(rs.getString("board_content"));
				boardDetail.setBoardView(rs.getInt("board_view"));
				boardDetail.setBoardRegdate(rs.getDate("board_regdate"));
				boardDetail.setUserId(rs.getInt("user_id"));
				boardDetail.setUserName(rs.getString("user_name"));
			}
			
			rs.close();
			pst.close();
			con.close();
			
		} catch (SQLException sqlex) {
			
			sqlex.printStackTrace();
		}
		
		System.out.println(boardDetail);
		
		return boardDetail;
	}
	
	// 게시글 작성
	public int registBoard(String boardTitle, String boardContent, int userId) {
		
		int result = 0;
		
		Connection con = null;
		
		String sql = "INSERT INTO t_board (board_title, board_content, user_id) "
				   + "VALUES (?, ?, ?)";
		
		try {
			con = ds.getConnection();
			con.setAutoCommit(false);
			
			PreparedStatement pst = con.prepareStatement(sql);
			pst.setString(1, boardTitle);
			pst.setString(2, boardContent);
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

	// 게시글 수정
	public int updateBoard(int boardId, String boardTitle, String boardContent) {
		
		int result = 0;
		
		Connection con = null;
		
		String sql =  "UPDATE t_board "
					+ "SET board_title=? , board_content=? "
					+ "WHERE board_id=? ";
		
		try {
			con = ds.getConnection();
			con.setAutoCommit(false);
			
			PreparedStatement pst = con.prepareStatement(sql);
			pst.setString(1, boardTitle);
			pst.setString(2, boardContent);
			pst.setInt(3, boardId);
			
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

	// 게시글 삭제
	public int deleteBoard(int boardId) {
		
		int result = 0;
		
		Connection con = null;
		
		String sql =  "DELETE FROM t_board "
					+ "WHERE board_id=? ";
		
		try {
			con = ds.getConnection();
			con.setAutoCommit(false);
			
			PreparedStatement pst = con.prepareStatement(sql);
			pst.setInt(1, boardId);
			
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

	// 게시글 조회수 증가
	public int increaseView(int boardId) {
		
		int result = 0;
		
		Connection con = null;
		
		String sql =  "UPDATE t_board "
					+ "SET board_view = board_view + 1 "
					+ "WHERE board_id=? ";
		
		try {
			con = ds.getConnection();
			con.setAutoCommit(false);
			
			PreparedStatement pst = con.prepareStatement(sql);
			pst.setInt(1, boardId);
			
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
