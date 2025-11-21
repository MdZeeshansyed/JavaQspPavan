package com.Qspider_Method_OverRiding;

class Window8{
	void start()
	{
		System.out.println("Tiles view");
	}
}
class Window10 extends Window8{
	void start()
	{
		System.out.println("List view");
	}
}
class Winddow11 extends Window10{
	void start()
	{
		System.out.println("Box view");
	}
}
public class MainClassWindow {

	public static void main(String[] args) {
		Window8 w8 = new Window8();
		w8.start();
		Window10 w10 = new Window10();
		w10.start();
		Winddow11 w11 = new Winddow11();
		w11.start();
		
	}

}
