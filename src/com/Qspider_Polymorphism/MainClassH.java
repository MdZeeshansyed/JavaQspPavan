package com.Qspider_Polymorphism;

public class MainClassH {

	public static void main(String[] args) {
		InPatient ip = new InPatient();
		Hospital.giveTreatment(ip);
		
		OutPatient op = new OutPatient();
		Hospital.giveTreatment(op);

	}

}
