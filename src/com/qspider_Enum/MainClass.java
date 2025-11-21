package com.qspider_Enum;

enum States {
	SOLID, LIQUID, GAS
}
public class MainClass {
	public static void main(String[] args) {
		States s = States.GAS;
		System.out.println(s);
		States s1 = States.LIQUID;
		System.out.println(s1);
		States s2 = States.SOLID;
		System.out.println(s2);
	}
}