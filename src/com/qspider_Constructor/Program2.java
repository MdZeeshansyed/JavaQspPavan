package com.qspider_Constructor;

class Hotel
{
	Hotel(int a)
	{
		this("ABC");
		System.out.println("KFC");
	}
	Hotel(double d)
	{
		this(2);
		System.out.println("McDonalds");
	}
	Hotel(String s)
	{
		System.out.println("Burgar King");
	}
}

public class Program2 {
	public static void main(String[] args) {
		Hotel h = new Hotel(2.0);	
	}
}
