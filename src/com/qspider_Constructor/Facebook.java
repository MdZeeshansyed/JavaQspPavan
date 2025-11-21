package com.qspider_Constructor;

public class Facebook {
	String username;
	String password;
	String email;
	Long phone_no;

	public Facebook(String username, String password){
		this.username = username;
		this.password = password;
	}
	public Facebook(String username, String password, String email) {
		this(username, password);
		this.email = email;
	}
	public Facebook(String username, String password, String email, Long phone_no) {
		this(username, password, email);
		this.phone_no = phone_no;
	}
	
	

}
