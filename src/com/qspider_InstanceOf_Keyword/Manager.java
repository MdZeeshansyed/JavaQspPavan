package com.qspider_InstanceOf_Keyword;

public class Manager {
	
	static void reviewWork (Software_Engineer s)
	{
		if(s != null)
		{
			s.meeting();
			if(s instanceof Developer)
			{
				Developer dev = (Developer) s;
				dev.coding();
			}
			else if(s instanceof Tester)
			{
				Tester qa = (Tester)s;
				qa.testing();
			}
		}
	}
}
