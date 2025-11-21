package com.qspider_Static_Menber;

class Sample{
	static int x = 20;
	static int y = 40;
	static void disp() 
	{
		System.out.println("executing disp()........");
	}
	static void play() 
	{
		System.out.println("executing play()........");
	}
}
public class MainClass1 {

	public static void main(String[] args) {
		System.out.println(Sample.x);
		System.out.println(Sample.y);
		Sample.disp();
		Sample.play();
	}

}
