package com.board.model;

public class UserDTO {

	private int user_num;
	private String user_id;
	private String user_pw;
	private String user_name;
	private String user_email;
	private String user_role;
	private String user_regDate;

	
	public int getUser_num() {
		return user_num;
	}
	public void setUser_num(int user_num) {
		this.user_num = user_num;
	}

	public String getUser_id() {
		return user_id;
	}
	public void setUser_id(String user_id) {
		this.user_id = user_id;
	}

	public String getUser_pw() {
		return user_pw;
	}
	public void setUser_pw(String user_pw) {
		this.user_pw = user_pw;
	}

	public String getUser_name() {
		return user_name;
	}
	public void setUser_name(String user_name) {
		this.user_name = user_name;
	}

	public String getUser_email() {
		return user_email;
	}
	public void setUser_email(String user_email) {
		this.user_email = user_email;
	}

	public String getUser_role() {
		return user_role;
	}
	public void setUser_role(String user_role) {
		this.user_role = user_role;
	}

	public String getUser_regDate() {
		return user_regDate;
	}
	public void setUser_regDate(String user_regDate) {
		this.user_regDate = user_regDate;
	}
}

