package com.Qspider_Abstraction;

abstract class Android {
	void services() 
	{
		
	}
	abstract void ui();
}
class vivo extends Android
{
	@Override
	void ui()
	{
		System.out.println("Funtouch OS");
	}
}
class oppo extends Android
{
	@Override
	void ui()
	{
		System.out.println("color OS");
	}
}
class samsung extends Android
{
	@Override
	void ui()
	{
		System.out.println("One UI");
	}
}