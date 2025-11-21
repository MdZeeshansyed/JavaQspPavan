package com.qspider_Has_A_Relationship;

class Camera
{
	void photo()
	{
		System.out.println("Photo");
	}
}

class SimCard
{
	void services()
	{
		System.out.println("call/Messag");
	}
}

class Mobile
{
	Camera cam = new Camera();
	SimCard sim;
	Mobile(SimCard sim)
	{
		this.sim = sim;
	}
}
public class MainClass {
	public static void main(String[] args) {
		SimCard sim = new SimCard();
		Mobile mob = new Mobile(sim);
		mob.cam.photo();
		mob.sim.services();
		
	}

}
