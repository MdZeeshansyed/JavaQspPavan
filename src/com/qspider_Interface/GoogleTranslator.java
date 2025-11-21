package com.qspider_Interface;

public class GoogleTranslator {
	static void translator(Language from, Language to)
	{
		if(from != null && to != null)
		{
			from.speak();
			System.out.println("to");
			to.speak();
		}
	}
}
