package com.Qspider_Method_Overloading;

class Sample{
	void help(int a) {
		System.out.println("Executing help(int)......");
	}
	void help(int a, int b) {
		System.out.println("Executing help(int, int)......");
	}
	void help(int a,int b , int c) {
		System.out.println("Executing help(int, int, int)......");
	}
}
public class MainClass2 {
	public static void main(String[] args) {
		Sample ref = new Sample();
		ref.help(2);
		ref.help(3, 4);
		ref.help(4, 0, 0);
	}
}
