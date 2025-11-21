package com.qspider_Enum;

class Demo{
	static class Sample
	{
		void test()
		{
			System.out.println("Executing test().............");
		}
	}
}
public class Inner_Class {

	public static void main(String[] args) {
		Demo.Sample ref = new Demo.Sample();
		ref.test();
	}

}
