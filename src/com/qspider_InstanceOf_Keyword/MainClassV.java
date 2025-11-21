package com.qspider_InstanceOf_Keyword;

public class MainClassV {

	public static void main(String[] args) {
		Bike b = new Bike();
		VehicleSimulator.driveVehicle(b);
		System.out.println("-----------------");
		Jeep j = new Jeep();
		VehicleSimulator.driveVehicle(j);
		System.out.println("-----------------");
		Buggy y = new Buggy();
		VehicleSimulator.driveVehicle(y);
	}
}