package com.example.quiz_1150119.respose;

public class LonginRes extends BasicRes {

	private String email;
	
	private String name;
	
	private String phone;

	public LonginRes() {
		super();
		// TODO Auto-generated constructor stub
	}

	public LonginRes(int code, String msg) {
		super(code, msg);
		// TODO Auto-generated constructor stub
	}

	public LonginRes(int code, String msg, String email, String name, String phone) {
		super(code, msg);
		this.email = email;
		this.name = name;
		this.phone = phone;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}
	
	
}
