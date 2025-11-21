package com.Qspider_Method_Overloading;

class RazorPay{
	void Payment() {
		System.out.println("COD");
	}
	void Payment(String upi) {
		System.out.println("UPI");
	}
	void Payment(long card) {
		System.out.println("Card");
	}
	void Payment(String un, String pwd) {
		System.out.println("NetBanking");
	}
}
public class MainClass_RealTime {

	public static void main(String[] args) {
		RazorPay pay = new RazorPay();
		pay.Payment();
		pay.Payment(2333);
		pay.Payment("Pay");
		pay.Payment("Pay", "Hello");
	}

}
