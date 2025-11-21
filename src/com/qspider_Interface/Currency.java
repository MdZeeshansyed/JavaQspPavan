package com.qspider_Interface;

public interface Currency {
	
	void Convert();

}

class Rupee implements Currency
{

	@Override
	public void Convert() {
		System.out.println("Rupee");
		
	}
}

class Dollar implements Currency
{

	@Override
	public void Convert() {
		System.out.println("Dollar");
		
	}
}

class Euro implements Currency
{

	@Override
	public void Convert() {
		System.out.println("Euro");
		
	}
	
}