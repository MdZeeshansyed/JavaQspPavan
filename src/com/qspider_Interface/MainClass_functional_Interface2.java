package com.qspider_Interface;

public interface Demo
{
	static void test()
	{
		System.out.println("Executing test().........");
	}
}

interface Sample
{
	default void play()
	{
		System.out.println("Executing play............");
	}
}

class Example implements Sample1
{
	
}

public class MainClass_functional_Interface2 {
	public static void main(String[] args) {
		Demo.test();
		Sample ref = new Example();
		ref.play();

	}

}
