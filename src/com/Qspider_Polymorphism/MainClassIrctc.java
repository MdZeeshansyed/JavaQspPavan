package com.Qspider_Polymorphism;

class Irctc{
	void search(int trainNumber)
	{
		System.out.println("Train Details");
	}
	void search(String src, String dest)
	{
		System.out.println("Route Details");
	}
	void search(long pnr)
	{
		System.out.println("Ticket Details");
	}
}

public class MainClassIrctc {
	public static void main(String[] args) {
		Irctc ref = new Irctc();
		ref.search(12345);
		ref.search(123456789L);
		ref.search("Ksr", "Dbg");
		
	}

}
