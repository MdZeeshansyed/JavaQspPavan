package com.Qspider_Method_OverRiding;

class Daddy{
	void moterCycle() {
		System.out.println("Normal");
	}
}
class Gunda extends Daddy{
	@Override
	void moterCycle()
	{
		System.out.println("Abnormal");
	}
}
public class MainClassDaddy {

	public static void main(String[] args) {
		Daddy ref = new Daddy();
		ref.moterCycle();
		Gunda out = new Gunda();
		out.moterCycle();
		Daddy obj = new Gunda(); //SuperClass is accessing it's own method. Child class is just modifing superClass method, that's we will get the "Abnormal" output
		obj.moterCycle();
	}

}
