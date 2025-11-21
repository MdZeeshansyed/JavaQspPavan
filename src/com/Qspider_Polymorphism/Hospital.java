package com.Qspider_Polymorphism;

public class Hospital {
	static void giveTreatment(Patient p)
	{
		if(p != null)
		{
			p.takeTreatment();
		}
	}

}
