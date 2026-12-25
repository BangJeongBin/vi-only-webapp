package com.board.model;

public class PostDTO {

	private int post_num;
	private String user_id;
	private String post_title;
	private String post_content;
	private String post_pw;
	private String post_regDate;



	public int getPost_num() {
		return post_num;
	}
	public void setPost_num(int post_num) {
		this.post_num = post_num;
	}

	public String getUser_id() {
		return user_id;
	}
	public void setUser_id(String user_id) {
		this.user_id = user_id;
	}

	public String getPost_title() {
		return post_title;
	}
	public void setPost_title(String post_title) {
		this.post_title = post_title;
	}

	public String getPost_content() {
		return post_content;
	}
	public void setPost_content(String post_content) {
		this.post_content = post_content;
	}

	public String getPost_pw() {
		return post_pw;
	}
	public void setPost_pw(String post_pw) {
		this.post_pw = post_pw;
	}

	public String getPost_regDate() {
		return post_regDate;
	}
	public void setPost_regDate(String post_regDate) {
		this.post_regDate = post_regDate;
	}
}

