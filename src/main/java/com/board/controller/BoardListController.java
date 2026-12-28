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

@WebServlet("/board")
public class BoardListController extends HttpServlet {

	private final UserService userService = new UserService();

    	// 게시판 페이지 이동
    	@Override
    	protected void doGet(HttpServletRequest request, HttpServletResponse response) 
	    	throws ServletException, IOException {

		request.getRequestDispatcher("/views/board/boardList.jsp")
			.forward(request, response);
	}


}

