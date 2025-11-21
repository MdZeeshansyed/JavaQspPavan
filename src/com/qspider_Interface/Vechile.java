package com.qspider_Interface;

public interface Vechile {
	void start();
	void stop();
}
class Car implements Vechile
{

	@Override
	public void start() {
		System.out.println("Starting Car");
		
	}

	@Override
	public void stop() {
		System.out.println("Stoping Car");
		
	}
}

class Bike implements Vechile
{

	@Override
	public void start() {
		System.out.println("Starting Bike");
		
	}

	@Override
	public void stop() {
		System.out.println("Stoping Bike");
		
	}
	
}