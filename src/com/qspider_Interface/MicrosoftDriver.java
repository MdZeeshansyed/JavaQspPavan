package com.qspider_Interface;

public class MicrosoftDriver implements Driver{
	@Override
	public void connect()
	{
		System.out.println("Connected to Ms-SQL");
	}
}