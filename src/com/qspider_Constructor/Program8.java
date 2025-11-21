package com.qspider_Constructor;

class A
{
	
}

class B extends A
{
	B()
	{
		super(); //It will call default constructor of class A
		System.out.println("B() constructor");
	}
}

public class Program8 {
	public static void main(String[] args) {
		B ref = new B();
	}

}
