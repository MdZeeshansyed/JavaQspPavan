package com.Qspider_Abstraction;

public class MainClassT {

	public static void main(String[] args) {
		LoginPageTest l = new LoginPageTest();
		TestSuitT.executeTest(l);
		
		HomePageTest h = new HomePageTest();
		TestSuitT.executeTest(h);
		
		ProfilePageTest p = new ProfilePageTest();
		TestSuitT.executeTest(p);
	}

}
