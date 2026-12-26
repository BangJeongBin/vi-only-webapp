package com.board.controller;

import com.board.model.UserDTO;
import com.board.service.UserService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/login")
public class LoginController extends HttpServlet {

	private final UserService userService = new UserService();

    	// 로그인 페이지 이동
    	@Override
    	protected void doGet(HttpServletRequest request, HttpServletResponse response) 
	    	throws ServletException, IOException {

		request.getRequestDispatcher("/WEB-INF/views/auth/login.jsp")
			.forward(request, response);
    	}


    	// 로그인 요청 처리
    	@Override
    	protected void doPost(HttpServletRequest request, HttpServletResponse response) 
		throws ServletException, IOException {

		equest.setCharacterEncoding("UTF-8");
		response.setContentType("text/html; charset=UTF-8");

        	String user_id = request.getParameter("user_id");
        	String user_ps = request.getParameter("user_pw");

        	try {
            		UserDTO userDto = userService.login(user_id, user_pw);

            		// 로그인 실패
			if (userDto == null) {
                		request.setAttribute(
					"errorMessage", "아이디 또는 비밀번호가 올바르지 않습니다."
                		);

                		request.getRequestDispatcher("/WEB-INF/views/auth/login.jsp")
					.forward(request, response);
                		return;
            		}

            		HttpSession session = request.getSession();

            		session.setAttribute("user_id", user.getUser_id());
			session.setAttribute("user_name", user.getUser_name());

            		// 로그인 성공
            		response.sendRedirect(request.getContextPath() + "/index.jsp");

		} catch (SQLException e) {
			throw new ServletException("로그인 처리 중 오류가 발생했습니다.", e);
        	}
	}
}

