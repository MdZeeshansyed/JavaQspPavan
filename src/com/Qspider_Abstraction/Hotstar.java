package com.Qspider_Abstraction;

abstract public class Hotstar {
	void login()
	{
		System.out.println("Executing Login().......");
	}
	abstract void watch();
}
class HotstarFree extends Hotstar{
	@Override
	void watch()
	{
		System.out.println("Ads" + "Trailer");
	}
}
class HotstarVip extends Hotstar{
	@Override
	void watch()
	{
		System.out.println("Ad + Regional");
	}
}
class HotstarPremium extends Hotstar{
	@Override
	void watch()
	{
		System.out.println("Ad free + fulll access");
	}
}