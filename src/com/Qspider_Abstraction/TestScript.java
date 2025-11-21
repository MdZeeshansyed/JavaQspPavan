package com.Qspider_Abstraction;

abstract class TestScript {
	abstract void test();
	void report()
	{
		
	}
}
class LoginPageTest extends TestScript{
	@Override
	void test()
	{
		System.out.println("Testing Login Page");
	}
}
class HomePageTest extends TestScript{
	@Override
	void test()
	{
		System.out.println("Testing Home Page");
	}
}
class ProfilePageTest extends TestScript{
	@Override
	void test()
	{
		System.out.println("Testing Profile Page");
	}
}