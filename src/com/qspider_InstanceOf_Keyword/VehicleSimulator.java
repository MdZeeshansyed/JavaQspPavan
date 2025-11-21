package com.qspider_InstanceOf_Keyword;

import com.qspider_UpCasting.Vehicle;

public class VehicleSimulator {
	static void driveVehicle(Vehicle v)
	{
		if(v != null)
			if(v instanceof Bike)
		{
			System.out.println("Driving Vehicle");
		}
			else if(v instanceof Jeep) 
			{
				System.out.println("Driving Bike");
			}
			else if(v instanceof Buggy)
			{
				System.out.println("Driving Buggy");
			}
	}


}
