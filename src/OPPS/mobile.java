package OPPS;

public class mobile {
	
	String brand;
	double price;
	int storage;
	String os;
	String version;
	
	//behaviours
	void update_price(double arg) {
		System.out.println("updating the price of mobile");
		price = arg;//copy arg to price
	}
	void update_storage(int arg) {
		System.out.println("updating the storage of mobile");
		storage=arg;
	}
	void update_version(String arg) {
		System.out.println("updating the version of mobile OS");
		version = arg;
	}
	//print details
	void details() {
		System.out.println("Brand: "+brand+ "OS: "+os+ "version: "+ version+"price: "+ price+"storage: "+storage);
	}
}
class main1{
	public static void main(String[] args) {
		System.out.println("main method started");
		mobile m1 = new mobile();
		m1.brand= "samsung";
		m1.price= 30000.00;
		m1.storage= 128;
		m1.os="android";
		m1.version="11.4.2";
		m1.details();
		
		System.out.println("updating attribute of mobile");
		m1.update_price(400000.00);
		m1.update_storage(256);
		m1.update_version("12.1");
		
		m1.details();
		System.out.println("main method ended");
	}
}
