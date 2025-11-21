package com.qspider_InstanceOf_Keyword;

public class Software_Engineer {
	void meeting()
	{
		System.out.println("Meeting.........");
	}

}
class Developer extends Software_Engineer
{
	void coding() {
		System.out.println("Coding..............");
	}
}
class Tester extends Software_Engineer
{
	void testing()
	{
		System.out.println("Testing...............");
	}
}