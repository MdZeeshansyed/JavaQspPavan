package com.Qspider_Method_Overloading;

class Demo{
	void test(int a) {
		System.out.println("Executing test(int)......");
	}
	void test(double d) {
		System.out.println("Executing test(double)......");
	}
	void test(String s) {
		System.out.println("Executing test(String)......");
	}
}
public class MainClass1 {

	public static void main(String[] args) {
		Demo ref = new Demo();
		ref.test(1);
		ref.test(1.0);
		ref.test("Harry");
	}

}
