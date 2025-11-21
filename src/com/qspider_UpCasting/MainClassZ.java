package com.qspider_UpCasting;

public class MainClassZ {
	public static void main(String[] args) {
		Biryani b = new Biryani();
		Zomato.addDishes(b);
		
		Dosa d = new Dosa();
		Zomato.addDishes(d);
		
		Shawrma s = new Shawrma();
		Zomato.addDishes(s);
	

}
