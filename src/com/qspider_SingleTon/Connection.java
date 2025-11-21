package com.qspider_SingleTon;

public class Connection {
	private static Connection c = null;
	public static Connection getConnection()
	{
		if(c == null) {
			c = new Connection();
		}
		return c;
	}
	private Connection()
	{
		
	}
}
//SingleTon class  with lazy initialization
//Here the object of singleTon  class is created when the getter() method is called for the first time