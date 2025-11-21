package com.qspider_Interface;

public class Circle implements Shape{
	@Override
	public void draw() {
		System.out.println("Drawing Circle");
	}
}

class Square implements Shape{
	@Override
	public void draw()
	{
		System.out.println("Drawingg Square");
	}
}

class Triangle implements Shape{
	@Override
	public void draw()
	{
		System.out.println("Drawingg Triangle");
	}
}