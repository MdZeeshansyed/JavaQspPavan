package com.qspider_Interface;

interface alpha{
	void disp();
}

interface beta{
	void send();
}
class gamma implements alpha, beta{
	@Override
	public void disp(){
		System.out.println("Executing disp()......");
	}
	@Override
	public void send()
	{
		System.out.println("Executing send()......");
	}
}
public class MainClass3 {

	public static void main(String[] args) {
		gamma ref = new gamma();
		ref.disp();
		ref.send();
	}

}
