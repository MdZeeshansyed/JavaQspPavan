package com.Qspider_Method_Overloading;

class Facebook{
	void login(String username, String password){
		System.out.println("Login with Username & Password");
	}
	void login(long mobile_number, String password){
		System.out.println("Login with Mobile number & Password");
	}
}
public class MainClassFb {

	public static void main(String[] args) {
		Facebook fb = new Facebook();
		fb.login(73783992839L, "zeeshan");
		fb.login("zeeshan@123", "haha");
	}

}
