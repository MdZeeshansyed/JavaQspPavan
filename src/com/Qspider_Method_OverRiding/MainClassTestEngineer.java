package com.Qspider_Method_OverRiding;

class ManualTestEngineer{
	void test() 
	{
		System.out.println("Manual Testing");
	}
}
class AutomationTestEngineer extends ManualTestEngineer{
	@Override
	void test()
	{
		System.out.println("Automation Testing");
	}
}
public class MainClassTestEngineer {

	public static void main(String[] args) {
		ManualTestEngineer obj = new ManualTestEngineer();
		obj.test();
		AutomationTestEngineer ref = new AutomationTestEngineer();
		ref.test();
		ManualTestEngineer out = new AutomationTestEngineer();
		out.test();
	}

}
