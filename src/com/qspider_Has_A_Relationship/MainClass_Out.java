package com.qspider_Has_A_Relationship;

class Printer
{
	void print()
	{
		System.out.println("Printer is Printing");
	}
}

class Computer
{
	static Printer out = new Printer();
}
public class MainClass_Out {

	public static void main(String[] args) {
		Computer.out.print();
	}

}
