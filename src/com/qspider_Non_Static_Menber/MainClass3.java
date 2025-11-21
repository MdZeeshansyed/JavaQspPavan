package com.qspider_Non_Static_Menber;

class Example{
	char ch = 'A';
	boolean state = false;
	void alpha()
	{
		System.out.println("Executing alpha().......");
	}
	void play()
	{
		System.out.println("Executing play().......");
	}
}

public class MainClass3 {

	public static void main(String[] args) {
		Example obj = new Example();
		System.out.println(obj.ch);
		System.out.println(obj.state);
		obj.alpha();
		obj.play();
	}

}
