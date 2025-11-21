package com.qspider_UpCasting;

public class MainclassV {

	public static void main(String[] args) {
		Bike b = new Bike();
		Vehicle_Simulator.driveVehicle(b);
		
		Jeep j =  new Jeep();
		Vehicle_Simulator.driveVehicle(j);
		
		Buggy  y = new Buggy();
		Vehicle_Simulator.driveVehicle(y);
		
	}

}