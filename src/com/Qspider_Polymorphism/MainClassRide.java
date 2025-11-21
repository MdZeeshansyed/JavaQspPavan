package com.Qspider_Polymorphism;

class Parent{
	void marriage()
	{
		
	}
}
class Son extends Parent{
	@Override
	void marriage()
	{
		System.out.println("Love Marriage");
	}
}
class Daughter extends Parent{
	@Override
	void marriage()
	{
		System.out.println("Arrange Marriage");
	}
}
public class MainClassRide {

	public static void main(String[] args) {
		Parent p;
		p = new Son();
		p.marriage();
		
		p = new Daughter();
		p.marriage();
	}

}
