package com.qspider_Interface;

public class IBMDriver implements Driver {
	@Override
	public void connect()
	{
		System.out.println("Connected to DB2");
	}
}
