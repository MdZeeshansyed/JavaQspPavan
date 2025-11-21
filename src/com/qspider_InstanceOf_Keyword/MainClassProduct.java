package com.qspider_InstanceOf_Keyword;

public class MainClassProduct {

	public static void main(String[] args) {
		Mobile m = new Mobile();
		Flipkart.deliverProduct(m);
		
		System.out.println("-----------------");
		
		Television t = new Television();
		Flipkart.deliverProduct(t);
		
		System.out.println("------------------");
		
		Refregrator r = new Refregrator();
		Flipkart.deliverProduct(r);
	}

}
