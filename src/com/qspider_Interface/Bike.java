package com.qspider_Interface;

public class Bike implements Vechile {
	@Override
	public void start()
	{
		System.out.println("starting bike");
	}
	@Override
	public void stop() 
	{
		System.out.println("stoping bike");
	}
}