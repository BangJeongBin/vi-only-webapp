package com.board.model;

import com.board.model.PostDTO;
import com.board.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;

public class PostDAO {

	// 모든 게시글 리스트 조회
	public List<PostDTO> findAll() throws SQLException {

		List<PostDTO> list = new ArrayList<PostDTO>();

        	String sql = "SELECT * FROM board_posts ORDER BY post_num DESC";

	        try (
			Connection conn = DBConnection.getConnection();
            		PreparedStatement pstmt = conn.prepareStatement(sql);
	        ) {
			
			try (ResultSet rs = pstmt.executeQuery()) {
				while (rs.next()) {
					PostDTO postDto = new PostDTO();

					postDto.setPost_num(rs.getInt("post_num"));
					postDto.setUser_id(rs.getString("user_id"));
					postDto.setPost_title(rs.getString("post_title"));
					postDto.setPost_content(rs.getString("post_content"));
					postDto.setPost_pw(rs.getString("post_pw"));
					postDto.setPost_regDate(rs.getString("post_regDate"));

					list.add(postDto);
                		}
            		}
        	}
        	return list;
    	}


	// 게시글 삽입
	public int insertPost(PostDTO postDto) throws SQLException {
		
		int result = 0;

		String sql = "INSERT INTO board_posts (user_id, post_title, post_content, post_pw) VALUES (?, ?, ?, ?)";

		try (
			Connection conn = DBConnection.getConnection();
            		PreparedStatement pstmt = conn.prepareStatement(sql);

			pstmt.setString(1, postDto.getUser_id());
			pstmt.setString(2, postDto.getPost_title());
			pstmt.setString(3, postDto.getPost_content());
			pstmt.setString(4, postDto.getPost_pw());
		) {
			try (ResultSet rs = pstmt.executeQuery()) {
				result = pstmt.executeUpdate();
			}
		}
		return result;
	}

}

