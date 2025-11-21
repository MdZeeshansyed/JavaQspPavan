package com.Qspider_Method_Overloading;

class Gpay{
	void Pay() {
		System.out.println("Pay using QR Code");
	}
	void Pay(long l) {
		System.out.println("Pay using number");
	}
	void Pay(String s) {
		System.out.println("Pay using Account number");
	}
}
public class MainClassGpay {
	public static void main(String[] args) {
		Gpay out = new Gpay();
		out.Pay();
		out.Pay(1234567890l);
		out.Pay("ABC");
	}

}
