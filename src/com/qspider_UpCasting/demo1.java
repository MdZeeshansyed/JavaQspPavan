package com.qspider_UpCasting;

class Alpha{
	void test()
	{
		System.out.println("executing test()......");
	}
}
class Beta extends Alpha{
	void disp()
	{
		System.out.println("executing disp().......");
	}
}

public class demo1 {
	public static void main(String[] args) {
		Beta ref = new Beta();
		ref.disp();
		ref.test();
		Alpha obj = ref; //UpCasting  : Beta-----> Alpha
		obj.test();
	}

}
