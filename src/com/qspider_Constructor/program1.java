package com.qspider_Constructor;

class city{
	city(int a)
	{
		this("hello");
		System.out.println("Paris");
	}
	city(double d){
		this(2);
		System.out.println("London");
	}
	city(String s){
		System.out.println("New York");
	}
}

public class program1 {
	public static void main(String[] args) {
		city c = new city(3.0);
	}
}
