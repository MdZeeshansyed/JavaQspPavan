package com.qspider_SingleTon;

public class MainClassD {

	public static void main(String[] args) {
		Database d1 = Database.getDatabase();
		System.out.println(d1);
		Database d2 = Database.getDatabase();
		System.out.println(d2);
	}
}
//Singleton class with enthusiastic initialization 
//Here the object of singleton class is created and kept ready before the -
//- getter() method is called for the first time