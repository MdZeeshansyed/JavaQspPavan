package com.qspider_inheritance;


class Whatsapp1
{
	void message() {
		System.out.println("Message in whatsapp");
	}
}

class Whatsapp2 extends Whatsapp1
{
	void call() {
		System.out.println("Call in Whatsapp");
	}
}

class Whatsapp3 extends Whatsapp2
{
	void status() {
		System.out.println("Status in Whatsapp");
	}
}

public class MainClass3 {
	
	public static void main(String[] args) {
		Whatsapp1 w1 = new Whatsapp1();
		w1.message();
		Whatsapp2 w2 = new Whatsapp2();
		w2.message();
		w2.call();
		Whatsapp3 w3 = new Whatsapp3();
		w3.call();
		w3.message();
		w3.status();
	}
}
