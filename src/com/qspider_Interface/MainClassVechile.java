package com.qspider_Interface;

public class MainClassVechile {

	public static void main(String[] args) {
		Car c = new Car();
		VechileSimulator.Simulate(c);
		
		System.out.println("-------------------");
		
		Bike b = new Bike();
		VechileSimulator.Simulate(b);

	}
}