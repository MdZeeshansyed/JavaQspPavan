package com.Qspider_Polymorphism;

class TestManager{
	void test(int a)
	{
		System.out.println("Smoke Testing");
	}
	void test(double d)
	{
		System.out.println("Adhoc Testing");
	}
	void test(String s)
	{
		System.out.println("Regression Testing");
	}
}
public class MainClassTestManager {

	public static void main(String[] args) {
		TestManager mgr = new TestManager();
		mgr.test(1234);
		mgr.test(3.3);
		mgr.test("zee");
	}

}
