package com.qspider_Enum;

class Alpha
{
	class Beta
	{
		void disp()
		{
			System.out.println("Executing test().......");
		}
	}
}
public class Non_static_InnerClass {

	public static void main(String[] args) {
		Alpha.Beta  obj = new Alpha() .new Beta();
		obj.disp();
	}
}
//Non-static inner class is decleared without static keyword
//Non-static inner class properties can be accessed by  creating object of outer class