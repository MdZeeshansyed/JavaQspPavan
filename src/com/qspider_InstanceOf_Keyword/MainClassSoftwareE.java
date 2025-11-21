package com.qspider_InstanceOf_Keyword;

public class MainClassSoftwareE {

	public static void main(String[] args) {
		Developer d = new Developer();
		Manager.reviewWork(d);
		
		System.out.println("----------------");
		
		Tester t = new Tester();
		Manager.reviewWork(t);
	}

}
