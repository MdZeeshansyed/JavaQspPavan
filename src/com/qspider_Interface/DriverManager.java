package com.qspider_Interface;

public class DriverManager {
	static void registerDriver(Driver d){
		if(d != null)
		{
			d.connect();
		}
	}
}
