package com.qspider_Has_A_Relationship;

class Alpha
{
	void play()
	{
		System.out.println("Executing Alpha()----------");
	}
}

class Beta
{
	Alpha a = new Alpha();
}
public class MainClass2 {
	public static void main(String[] args) {
		Beta b = new Beta();
		b.a.play();
	}

}
