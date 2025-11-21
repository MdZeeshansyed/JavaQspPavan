package com.qspider_Non_Static_Menber;

class Delta{
	int p = 45;
	double q = 6.9;
	void run() 
	{
		System.out.println("Executing run()........");
	}
	void push() 
	{
		System.out.println("Executing push()........");
	}
}
public class MainClass2 {

	public static void main(String[] args) {
		Delta ref = new Delta();
		System.out.println(ref.p);
		System.out.println(ref.q);
		ref.push();
		ref.run();

	}

}
