package com.qspider_SingleTon;

public class Table {
	private static Table t = null;
	public static Table getTable()
	{
		if(t==null)
		{
			t = new Table();
		}
		return t;	
	}
	private Table()
	{
		
	}
}
