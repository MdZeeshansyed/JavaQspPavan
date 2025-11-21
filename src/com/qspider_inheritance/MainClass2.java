package com.qspider_inheritance;

class InstagramV1{
	void post() {
		System.out.println("Post in Instagram");
	}
}
class InstagramV2{
	void messenger() {
		System.out.println("Message in Instagram");
	}
}

public class MainClass2 {
	public static void main(String[] args) {
		InstagramV1 ref = new InstagramV1();
		ref.post();
		InstagramV2 obj = new InstagramV2();
		obj.messenger();	
	}
}
