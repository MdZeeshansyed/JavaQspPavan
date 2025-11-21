package com.Qspider_Method_OverRiding;

class FacebookOld{
	void reaction()
	{
		System.out.println("Like");
	}
}
class FacebookNew extends FacebookOld{
	@Override
	void reaction()
	{
		System.out.println("Like, Love, Wow, Sad, Angry, Haha");
	}
}
public class MainClassFb {

	public static void main(String[] args) {
		FacebookOld obj = new FacebookOld();
		obj.reaction();
		FacebookNew ref = new FacebookNew();
		ref.reaction();
		FacebookOld fb = new FacebookNew(); //UpCasting
		fb.reaction();
		
	}

}
