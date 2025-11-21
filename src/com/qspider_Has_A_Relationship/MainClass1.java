package com.qspider_Has_A_Relationship;

class Demo{
	void test()
	{
		System.out.println("Executing test()------------");
	}
}
class Sample
{
	Demo ref = new Demo();
}
public class MainClass1 {
	public static void main(String[] args) {
		Sample obj = new Sample();
		obj.ref.test();
	}

}