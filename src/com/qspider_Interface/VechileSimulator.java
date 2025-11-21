package com.qspider_Interface;

public class VechileSimulator {
	static void Simulate(Vechile v)
	{
		if(v != null)
		{
			v.start();
			v.stop();
		}
	}
}
