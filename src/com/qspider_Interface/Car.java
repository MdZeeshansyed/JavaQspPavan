package com.qspider_Interface;

public class Car implements Vechile {
	@Override
	public void start()
	{
		System.out.println("Starting Car");
	}
	@Override
	public void stop()
	{
		System.out.println("Stoping Car");
	}
}
