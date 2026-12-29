package com.board.controller;

import com.board.model.PostDTO;
import com.board.service.BoardService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.SQLException;
import java.util.*;

@WebServlet("/board/*")
public class BoardController extends HttpServlet {

	private final BoardService boardService = new BoardService();

    	// GET 요청 처리
    	@Override
    	protected void doGet(HttpServletRequest request, HttpServletResponse response) 
	    	throws ServletException, IOException {

		// UTF-8 인코딩 처리
		request.setCharacterEncoding("UTF-8");
		response.setCharacterEncoding("UTF-8");

		String path = request.getPathInfo();

		// 게시판 리스트
		if ("/list".equals(path)) {
			getList(request, response);

		// 게시글 상세
		} else if ("/detail".equals(path)) {
			getDetail(request, response);
		}
	}

	// POST 요청 처리
    	@Override
    	protected void doPost(HttpServletRequest request, HttpServletResponse response) 
	    	throws ServletException, IOException {

		// UTF-8 인코딩 처리
		request.setCharacterEncoding("UTF-8");
		response.setCharacterEncoding("UTF-8");

		String path = request.getPathInfo();

                // 게시글 작성
                if ("/write".equals(path)) {
                        postWrite(request, response);

                // 게시글 삭제
                } else if ("/delete".equals(path)) {
                        postDelete(request, response);
                }
	}



	// GET - 게시판 리스트
	private void getList(HttpServletRequest request, HttpServletResponse response) 
		throws ServletException, IOException {

		try {
			// 게시글 리스트 조회 Service 호출
			List<PostDTO> list = boardService.list();

			request.setAttribute("List", list);

			request.getRequestDispatcher("/views/board/boardList.jsp")
				.forward(request, response);

		} catch (SQLException e) {
			throw new ServletException("게시판 리스트 조회 중 오류가 발생했습니다.", e);
        	}
	}

	// GET - 게시글 상세
	private void getDetail(HttpServletRequest request, HttpServletResponse response) 
		throws ServletException, IOException {

	}


	// POST - 게시글 작성
	private void postWrite(HttpServletRequest request, HttpServletResponse response) 
		throws ServletException, IOException {

	}
	// POST - 게시글 삭제
	private void postDelete(HttpServletRequest request, HttpServletResponse response) 
		throws ServletException, IOException {

	}

}

