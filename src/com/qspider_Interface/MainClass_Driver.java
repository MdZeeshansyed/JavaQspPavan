package com.qspider_Interface;

public class MainClass_Driver {

	public static void main(String[] args) {
		OracleDriver od = new OracleDriver();
		DriverManager.registerDriver(od);
		
		System.out.println("-----------------------");
		
		MicrosoftDriver  ms = new MicrosoftDriver();
		DriverManager.registerDriver(ms);
		
		System.out.println("-----------------------");
		
		IBMDriver id = new IBMDriver();
		DriverManager.registerDriver(id);

	}
}