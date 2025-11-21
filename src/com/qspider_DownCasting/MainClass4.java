package com.qspider_DownCasting;

class A
{
	void read() {
		
	}
}
class B extends A{
	void write() {
		
	}
}
class C extends  B{
	void edit() {
		
	}
}
public class MainClass4 {
	public static void main(String[] args) {
		A a1 = new B();  //UpCasting : C----> A
		a1.read();
		
		B b1 = (B) a1; // DownCasting : A ----> B
		b1.read();
		b1.write();
		
		C c1 = (C) b1;
		c1.edit();
		c1.write();
		c1.edit();
	}

}
