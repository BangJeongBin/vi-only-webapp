package com.board.service;

import com.board.model.PostDAO;
import com.board.model.PostDTO;

import java.sql.SQLException;
import java.util.*;

public class BoardService {

	private final PostDAO postDao;

	public BoardService() {
		this.postDao = new PostDAO();
	}


	// 게시판 리스트
	public List<PostDTO> list() throws SQLException {

		// 게시글 리스트 조회
		List<PostDTO> postList = postDao.findAll();
		return postList;
	}

	// 게시글 삽입
	public int writeOk(PostDTO postDto) throws SQLException {

		// 게시글 삽입
		int result = postDao.insertPost(postDto);
		return result;
	}
}

