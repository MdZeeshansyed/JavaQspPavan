package com.qspider_inheritance;

class x_old{
	void post() {
		System.out.println("post......");
	}
}
class x_new extends x_old{
	void grok() {
		System.out.println("AI......");
	}
}
public class MainClass6 {

	public static void main(String[] args) {
		x_old ref = new x_old();
		ref.post();
		x_new ref1 = new x_new();
		ref1.grok();
		ref1.post();
	}

}
