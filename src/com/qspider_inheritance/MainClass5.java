package com.qspider_inheritance;

class testScript1{
	void test()
	{
		System.out.println("test script executed......");
	}
}

class testscript2 extends testScript1{
	void report()
	{
		System.out.println("report creating.......");
	}
}
public class MainClass5 {
	public static void main(String[] args) {
		testScript1 obj = new testScript1();
		obj.test();
		testscript2 obj1 = new testscript2();
		obj1.report();
		obj1.test();
	}
}
