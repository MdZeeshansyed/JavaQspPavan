package com.oopsPrac;

public class RealTimeOverriding {
	void loan() {
		System.out.println("2% intrest");
	}
}

class Demo extends RealTimeOverloading{
	void loan() {
		System.out.println("3% intrest");
	}
}