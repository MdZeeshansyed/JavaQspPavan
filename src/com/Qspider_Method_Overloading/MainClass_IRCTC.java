package com.Qspider_Method_Overloading;

class Irctc{
	void search(int trainNumber) {
		System.out.println("Search with Train Number");
	}
	void search(String src, String  dest) {
		System.out.println("Search with source and destination");
	}
	void search(long pnr) {
		System.out.println("Search with PNR");
	}
}
public class MainClass_IRCTC {

	public static void main(String[] args) {
		Irctc ref = new Irctc();
		ref.search(55514);
		ref.search(1234567890l);
		ref.search("Ksr", "Dbg");
	}

}
