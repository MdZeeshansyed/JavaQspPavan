package com.Qspider_Polymorphism;

public class MainClassC {

	public static void main(String[] args) {
		DebitCard c1 = new DebitCard();
		ShopC.Payment(c1);
		
		CreditCard c2 = new CreditCard();
		ShopC.Payment(c2);
	}
}
