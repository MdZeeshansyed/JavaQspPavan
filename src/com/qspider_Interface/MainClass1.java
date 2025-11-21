package com.qspider_Interface;

interface demo
{
	void test();
}
class Sample implements demo
{
	@Override
	public void test()
	{
		System.out.println("Executing test()........");
	}
}
public class MainClass1 {

	public static void main(String[] args) {
		demo obj = new Sample();
		obj.test();
	}

}
