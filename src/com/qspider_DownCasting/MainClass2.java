package com.qspider_DownCasting;
class Alpha
{
	void play() {
		System.out.println("executing play()........");
	}
}
class Beta extends Alpha
{
	void send() {
		System.out.println("executing send().....");
	}
}
public class MainClass2 {

	public static void main(String[] args) {
		Alpha a = new Beta();
		a.play();
		Beta b = (Beta)a; //DownCasting : Alpha-------> Beta
		b.play();
		b.send();

	}

}
