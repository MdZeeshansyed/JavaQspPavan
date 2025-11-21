package com.qspider_Interface;

public class MainClassCurrency {

	public static void main(String[] args) {
		Rupee r = new Rupee();
		Dollar d = new Dollar();
		Euro e = new Euro();
		
		CurrencyConverter.convertCurrency(r, e);
		CurrencyConverter.convertCurrency(e, d);
		CurrencyConverter.convertCurrency(d, r);
	}

}
