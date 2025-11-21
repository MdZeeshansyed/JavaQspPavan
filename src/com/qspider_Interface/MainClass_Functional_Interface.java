package com.qspider_Interface;

@FunctionalInterface
interface Provider
{
	void provider();
	
}

public class MainClass_Functional_Interface {

	public static void main(String[] args) {
		Provider ref =() -> {
			System.out.println("Executing lamda for provide() method");
		};
		ref.provider();

	}

}
