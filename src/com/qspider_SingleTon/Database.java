package com.qspider_SingleTon;

public class Database {
	private static Database db = new Database();
	public static Database getDatabase()
	{
		if(db == null)
		{
			db = new Database();
		}
		return db;
	}
	private Database()
	{
		
	}
}
