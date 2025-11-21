package com.qspider_Interface;

public class CurrencyConverter {
	static void convertCurrency(Currency from, Currency to)
	{
		if(from != null && to != null)
		{
			from.Convert();
			System.out.println("to");
			to.Convert();
		}
	}
}
