package com.qspider_UpCasting;

public class MainClassF {
	public static void main(String[] args) {
		Apple a = new Apple();
		FruitBasket.addToBasket(a);
		
		Banana b = new Banana();
		FruitBasket.addToBasket(b);
		
		Mango m = new Mango();
		FruitBasket.addToBasket(m);
		
		
	}

}
