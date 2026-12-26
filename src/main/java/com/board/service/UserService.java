package com.board.service;

import com.board.modle.UserDAO;
import com.board.model.UserDTO;

import java.sql.SQLException;

public class UserService {

    private final UserDAO userDAO;

    public UserService() {
        this.userDAO = new UserDAO();
    }


    // 회원 로그인
    public UserDTO login(String user_id, String user_pw) throws SQLException {

        // 아이디로 회원 조회
        UserDTO userDto = userDAO.findByUsername(user_id.trim());

        // 회원이 존재하지 않는 경우
	if (userDto == null) {
            return null;
        }

        // 비밀번호 검증
        if (!user_pw.equals(userDto.getUser_pw())) {
            return null;
        }
        return userDto;
    }
}

