package com.qspider_Interface;

interface A
{
	void test();
}

interface B
{
	void test();
}

class C implements A,B
{

	@Override
	public void test() {
		System.out.println("Executing test()........");
	}
}

public class MainClass_functional_Interface3 {

	public static void main(String[] args) {
	C ref  = new C();
	ref.test();
	}
}
