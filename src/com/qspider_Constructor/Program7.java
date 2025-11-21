package com.qspider_Constructor;

class A {
	A()
	{
		System.out.println("Alpha() constrructor");
	}
}
class B extends A
{
	//
}

public class Program7 {
	public static void main(String[] args) {
		B ref = new B();
	}
}
