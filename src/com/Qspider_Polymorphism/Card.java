package com.Qspider_Polymorphism;

public class Card {
	void swipe()
	{
		System.out.println("Please Wait");
	}

}
class DebitCard extends Card{
	@Override
	void swipe()
	{
		System.out.println("Balance Reduced");
	}
}
class CreditCard extends Card{
	@Override
	void swipe()
	{
		System.out.println("Due Increases");
	}
}
