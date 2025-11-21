package com.qspider_Java_Bean_class;

public class MainClassA {

	public static void main(String[] args) {
		Account a = new Account();
		a.setAccount_balance(5678);
		a.setAccount_number(4356789);
		System.out.println("Account number: "+ a.getAccount_number());
		System.out.println("Account Balance: "+ a.getAccount_balance());
	}
}
