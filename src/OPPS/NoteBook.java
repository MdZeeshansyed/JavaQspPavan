package OPPS;

public class NoteBook {
	String brand;
	int pages;
	double price;
	String size;
	
	void open() {
		System.out.println("openig book");
	}
	void turnpage() {
		System.out.println("turning pages");
	}
	void close() {
		System.out.println("close book");
	}

}
class mainclass{
	public static void main(String[] args) {
		System.out.println("main method started");
		NoteBook nb = new NoteBook();
		nb.brand = "class";
		System.out.println("main method started");

	}
}
