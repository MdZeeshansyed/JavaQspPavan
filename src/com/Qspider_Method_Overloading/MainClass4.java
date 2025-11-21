package com.Qspider_Method_Overloading;

class TestScript {
	void execute(int a) {
		System.out.println("executing tests in chrome");
	}
	void execute(double d) {
		System.out.println("executing tests in edge");
	}
	void execute(String s) {
		System.out.println("executing tests in firefox");
	}
}
public class MainClass4 {

	public static void main(String[] args) {
		TestScript out = new TestScript();
		out.execute(5.3);
		out.execute(3);
		out.execute("ABc");
	}

}
