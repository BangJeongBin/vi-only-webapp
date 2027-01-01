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
import java.io.PrintWriter;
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
		response.setContentType("text/html; charset=UTF-8");

		String path = request.getPathInfo();

		// 게시판 리스트
		if ("/list".equals(path)) {
			getList(request, response);

		// 게시글 상세
		} else if ("/content".equals(path)) {
			getContent(request, response);

		// 게시글 작성
		} else if ("/write".equals(path)) {
			getWrite(request, response);
		}
	}

	// POST 요청 처리
    	@Override
    	protected void doPost(HttpServletRequest request, HttpServletResponse response) 
	    	throws ServletException, IOException {

		// UTF-8 인코딩 처리
		request.setCharacterEncoding("UTF-8");
		response.setContentType("text/html; charset=UTF-8");

		String path = request.getPathInfo();

                // 게시글 작성
                if ("/writeOk".equals(path)) {
                        postWriteOk(request, response);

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
	private void getContent(HttpServletRequest request, HttpServletResponse response) 
		throws ServletException, IOException {

                int post_num = Integer.parseInt(request.getParameter("num").trim());

		try {
			// 글번호로 게시글 조회
			PostDTO content = boardService.content(post_num);

			request.setAttribute("Content", content);

			request.getRequestDispatcher("/views/board/boardContent.jsp")
				.forward(request, response);

		} catch (SQLException e) {
			throw new ServletException("게시판 본문 조회 중 오류가 발생했습니다.", e);
		}
	}

	// GET - 게시글 작성
	private void getWrite(HttpServletRequest request, HttpServletResponse response) 
		throws ServletException, IOException {

		// 단순한 페이지 이동
                String user_id = request.getParameter("user_id").trim();

                request.setAttribute("userId", user_id);
                request.getRequestDispatcher("/views/board/boardWrite.jsp")
                        .forward(request, response);
	}


	// POST - 게시글 작성
	private void postWriteOk(HttpServletRequest request, HttpServletResponse response) 
		throws ServletException, IOException {
		
		try {
			String user_id = request.getParameter("user_id").trim();
			String post_title = request.getParameter("post_title").trim();
			String post_content = request.getParameter("post_content");
			String post_pw = request.getParameter("post_pw").trim();

			// 입력값 DTO 객체에 저장
			PostDTO postDto = new PostDTO();

			postDto.setUser_id(user_id);
			postDto.setPost_title(post_title);
			postDto.setPost_content(post_content);
			postDto.setPost_pw(post_pw);

			// 게시글 추가 Service 호출
			int result = boardService.writeOk(postDto);

			PrintWriter out = response.getWriter();

			if (result > 0) {
				out.println("<script>");
			 	out.println("alert('게시글 작성 성공')");
			 	out.println("location.href='" + request.getContextPath() + "/board/list'");
			 	out.println("</script>");
			} else {
				out.println("<script>");
				out.println("alert('게시글 작성 실패. 관리자에게 문의하세요.')");
				out.println("history.back()");
				out.println("</script>");
			}
		} catch (SQLException e) {
			throw new ServletException("게시판 리스트 조회 중 오류가 발생했습니다.", e);
		}
	}

	// POST - 게시글 삭제
	private void postDelete(HttpServletRequest request, HttpServletResponse response) 
		throws ServletException, IOException {

	}

}

