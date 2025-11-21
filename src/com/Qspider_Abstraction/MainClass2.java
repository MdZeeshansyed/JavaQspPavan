package com.Qspider_Abstraction;

abstract class Delta{
	void help()
	{
		System.out.println("Executing help().....");
	}
	void run() 
	{
		System.out.println("Executing run()......");
	}
}
class Example extends Delta
{
	
}
public class MainClass2 {

	public static void main(String[] args) {
		Delta ref = new Example();
		ref.help();
		ref.run();
	}

}
