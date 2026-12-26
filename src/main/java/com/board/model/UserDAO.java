package com.board.model;

import com.board.model.UserDTO;
import com.board.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDAO {

	// user_id로 사용자 정보 조회
	public UserDTO findByUserId(String user_id) throws SQLException {

        	String sql = "SELECT * FROM board_users WHERE user_id = ?";

	        try (
			Connection conn = DBConnection.getConnection();
            		PreparedStatement pstmt = conn.prepareStatement(sql)
	        ) {
			pstmt.setString(1, user_id);
			
			try (ResultSet rs = pstmt.executeQuery()) {
				if (rs.next()) {
					UserDTO userDto = new UserDTO();

					userDto.setUser_num(rs.getInt("user_num"));
					userDto.setUser_id(rs.getString("user_id"));
					userDto.setUser_pw(rs.getString("user_pw"));
					userDto.setUser_name(rs.getString("user_name"));
					userDto.setUser_email(rs.getString("user_email"));
					userDto.setUser_role(rs.getString("user_role"));
					userDto.setUser_regDate(rs.getString("user_regDate"));

					return userDto;
                		}
            		}
        	}
        	return null;
    	}

}

