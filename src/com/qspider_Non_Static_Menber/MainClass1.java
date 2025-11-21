package com.qspider_Non_Static_Menber;

class Beta
{
	int i = 25;
	void test()
	{
		System.out.println("Executing test()......");
	}
}
public class MainClass1 {

	public static void main(String[] args) {
		System.out.println(new Beta().i);
		new Beta().test();
	}

}
