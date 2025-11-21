package com.qspider_DownCasting;
class Demo
{
	
}
class Sample extends Demo
{
	
}
public class MainClaas {

	public static void main(String[] args) {
	Demo ref = new Sample();
	Sample obj = (Sample)ref; //DownCasting  : Demo ---> Sample
	System.out.println(ref);
	System.out.println(obj);

	}

}
