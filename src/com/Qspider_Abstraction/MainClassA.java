package com.Qspider_Abstraction;

public class MainClassA {

	public static void main(String[] args) {
		vivo v = new vivo();
		ShopA.displayPhoneProperties(v);
		
		oppo o = new oppo();
		ShopA.displayPhoneProperties(o);
		
		samsung s = new samsung();
		ShopA.displayPhoneProperties(s);
	
	}

}
