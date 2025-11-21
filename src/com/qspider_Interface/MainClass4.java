package com.qspider_Interface;

class Helper{
	void run()
	{
		System.out.println("Executing run()........");
	}
}
interface Utility{
	void  serve();
}
class ServiceProvider extends Helper implements Utility{
	@Override
	public void serve()
	{
		System.out.println("Executing serve()........");
	}
}
public class MainClass4 {

	public static void main(String[] args) {
		ServiceProvider  sp = new ServiceProvider();
		sp.run();
		sp.serve();

	}

}
