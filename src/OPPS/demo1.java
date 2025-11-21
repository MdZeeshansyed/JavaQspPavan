package OPPS;

public class demo1 {

	public static void main(String[] args) {
		System.out.println("demo1 class started");
		d1.test();
		System.out.println("demo1 class started");

	}
	public static class d1{
		int x = 23;
		static void test() {
			System.out.println("test method started");
		}
	}

}
