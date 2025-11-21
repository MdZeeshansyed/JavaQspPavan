package com.oopsPrac;

public class RealTimeOverloading {

	void login(long mobileNo, String pwd) {
		System.out.println("login with mobileNo");
	}
	void login(String emailId, String pwd) {
		System.out.println("login with emailId");
	}

}
