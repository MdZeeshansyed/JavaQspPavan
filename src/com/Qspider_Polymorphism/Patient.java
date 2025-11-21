package com.Qspider_Polymorphism;

public class Patient {
	void takeTreatment()
	{
		
	}
}
class InPatient extends Patient{
	@Override
	void takeTreatment() {
		System.out.println("Treatment in Hospital");
	}
}
class OutPatient extends Patient{
	@Override
	void takeTreatment()
	{
		System.out.println("Treatment in Home");
	}
}