package com.qspider_inheritance;

class alpha{
	void M1(){
		System.out.println("M1 executing......");
	}
}
class beta extends alpha{
	void M2() {
		System.out.println("M2 is executing");
	
	}
}

public class MainClass {
	public static void main(String[] args) {
		alpha a = new alpha();
		a.M1();
		beta b = new beta();
		b.M1();
		b.M2();
	}
}
