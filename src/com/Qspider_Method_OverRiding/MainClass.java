package com.Qspider_Method_OverRiding;

class Demo{
	void play()
	{
		System.out.println("Cricket Football Basketball");
	}
}

class Sample extends Demo{
	@Override
	void play()
	{
		System.out.println("Pubg FreeFire Cod");
	}
}
public class MainClass {

	public static void main(String[] args) {
		Demo ref =new Demo();
		ref.play();
		Sample obj = new Sample();
		obj.play();
	}

}
