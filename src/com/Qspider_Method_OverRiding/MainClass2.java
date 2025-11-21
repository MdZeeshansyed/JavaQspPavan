package com.Qspider_Method_OverRiding;

class Parent{
	void WatchTv() 
	{
		System.out.println("News/Serial");
	}
}
class Child extends Parent{
	@Override
	void WatchTv()
	{
		System.out.println("Movie/WebSeries");
	}
}
public class MainClass2 {

	public static void main(String[] args) {
		Parent obj = new Parent();
		obj.WatchTv();
		Child ref = new Child();
		ref.WatchTv();
	}

}
