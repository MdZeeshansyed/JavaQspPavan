package com.qspider_DownCasting;
class Delta
{
	int x = 100;
}
class Example extends Delta
{
	int y =200;
}
public class Mainclass3 {

	public static void main(String[] args) {
		Delta ref = new Example();
		System.out.println(ref.x);
		Example obj = (Example)ref; //DownCasting : Delta-----> Example
		System.out.println(obj.x);
		System.out.println(obj.y);
	}

}
