package com.Qspider_Abstraction;

public class Content_ManagerH {
	static void accessContent(Hotstar hs) 
	{
		if(hs!= null)
		{
			hs.login();
			hs.watch();
		}
	}

}
