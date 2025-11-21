package com.qspider_UpCasting;

public class MainClassP {

	public static void main(String[] args) {
		Mobile m = new Mobile();
		Flipkart.addToKart(m);
		
		Television t = new Television();
		Flipkart.addToKart(t);
		
		Refrigerator r = new Refrigerator();
		Flipkart.addToKart(r);
	}
}