package com.Qspider_Abstraction;

class TestSuitT {
	static void executeTest(TestScript ts)
	{
		if(ts != null)
		{
			ts.report();
			ts.test();
		}
	}
}