package com.qspider_Static_Menber;

class Alpha{
	static char ch = 'a';
	static double val = 4.5;
	static void help()
	{
		System.out.println("Executing help()........");
	}
}
public class MainClass2 {

	public static void main(String[] args) {
		System.out.println(Alpha.ch);
		System.out.println(Alpha.val);
		Alpha.help();
	}

}
