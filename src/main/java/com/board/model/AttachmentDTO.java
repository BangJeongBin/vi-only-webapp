package com.board.model;

public class AttachmentDTO {

	private int attach_num;
	private int post_num;
	private String og_attach_name;
	private int attach_size;
	private String attach_uploadDate;


	public int getAttach_num() {
		return attach_num;
	}
	public void setAttach_num(int attach_num) {
		this.attach_num = attach_num;
	}

	public int getPost_num() {
		return post_num;
	}
	public void setPost_num(int post_num) {
		this.post_num = post_num;
	}

	public String getOg_attach_name() {
		return og_attach_name;
	}
	public void setOg_attach_name(String og_attach_name) {
		this.og_attach_name = og_attach_name;
	}

	public int getAttach_size() {
		return attach_size;
	}
	public void setAttach_size(int attach_size) {
		this.attach_size = attach_size;
	}

	public String getAttach_uploadDate() {
		return attach_uploadDate;
	}
	public void setAttach_uploadDate(String attach_uploadDate) {
		this.attach_uploadDate = attach_uploadDate;
	}
}

