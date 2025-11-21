package com.qspider_InstanceOf_Keyword;

public class Flipkart{
	static  void deliverProduct(Product p) {
	if(p instanceof Television)
	{
		System.out.println("Deliver it on Bike/Scooter");
	}
	else if(p instanceof Mobile)
	{
		System.out.println("Deliver it on mini truck");

	}
	else if(p instanceof Refregrator)
	{
		System.out.println("Deliver it on truck");
		}
	}
}