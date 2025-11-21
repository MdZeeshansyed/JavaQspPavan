package com.qspider_inheritance;

class swiggyOld
{
	void foodDelivery() {
		System.out.println("food delivered.......");
	}
}

class swiggyNew extends swiggyOld
{
	void productDelivery() {
		System.out.println("product on the way......");
	}
}
public class MainClass4 {
	public static void main(String[] args) {
		swiggyOld s = new swiggyOld();
		s.foodDelivery();
		swiggyNew s1 = new swiggyNew();
		s1.productDelivery();
		s1.foodDelivery();
		
	}
}
