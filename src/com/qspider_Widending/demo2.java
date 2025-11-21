package com.qspider_Widending;

class demo{
	void test(float arg) {
		System.out.println("Value: "+ arg);
	}
}


public class demo2 {
	public static void main(String[] args) {
		demo ref  = new demo();
		ref.test(2.4f);
		ref.test(45);
		ref.test('a');
	}

}