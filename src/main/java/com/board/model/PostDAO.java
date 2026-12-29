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
            		PreparedStatement pstmt = conn.prepareStatement(sql)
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

}

