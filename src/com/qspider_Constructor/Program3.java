package com.qspider_Constructor;

class Amazon
{
	Amazon(){
		System.out.println("Java code to initialize shopping");
	}
	Amazon(double fees){
		this();
		System.out.println("java code to initialize prime");
	}
}

public class Program3 {
	public static void main(String[] args) {
		Amazon a = new Amazon(88.0);
	}

}
