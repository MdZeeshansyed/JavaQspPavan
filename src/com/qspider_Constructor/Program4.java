package com.qspider_Constructor;

class demo
{
	demo(){
		System.out.println("Demo() Constructor");
	}
}
class Sample extends demo
{
	Sample()
	{
		super();
		System.out.println("Sample() Constructor");
	}
}

public class Program4 {
	public static void main(String[] args) {
		Sample ref = new Sample();
	}

}
