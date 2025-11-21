package com.Qspider_Polymorphism;

class Flipcart{
	void payment() {
		System.out.println("COD");
	}
	void payment(int Upi) {
		System.out.println("UPI: Cashback");
	}
	void payment(long card) {
		System.out.println("Card: No cost EMI");
	}
	void payment(String un, String pwd) {
		System.out.println("Netbanking: 5% Cashback");
	}
}
public class MainClassFlipkark {

	public static void main(String[] args) {
		Flipcart obj = new Flipcart();
		obj.payment();
		obj.payment(12345567);
		obj.payment(123456789l);
		obj.payment("zee", "123");
	}
}