package com.Qspider_Method_Overloading;

class Example{
	void disp(int a, String s)
	{
		System.out.println("Executing disp(int, String)......");
	}
	void disp(String s, int a)
	{
		System.out.println("Executing disp(String, int)......\"");
	}
}
public class MainClass3 {
	public static void main(String[] args) {
		Example ex = new Example();
		ex.disp(3, "abc");
		ex.disp("ABC", 9);
	}
}
