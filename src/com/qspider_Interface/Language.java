package com.qspider_Interface;

public interface Language {

	void speak();
}
public class English implements Language{

	@Override
	public void speak() {
		System.out.println("English");
		
	}
}

public class Kannada implements Language{

	@Override
	public void speak() {
		
		
	}
}