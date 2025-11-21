package Constructor_overriding;

import java.util.Scanner;

public class StudentHelper {

	static void displayStudentDetails(Student s) {
		if(s!=null) {
			System.out.println("id : "+s.id);
			System.out.println("cgpa : "+s.cgpa);
			System.out.println("yop : "+s.yop);
		}
	}
	static Student createStudent() {
		Scanner scn = new Scanner(System.in);
		System.out.println(System.in);
		System.out.println("Enter id");
		int id = scn.nextInt();
		System.out.println("enter cgpa");
		double cgpa = scn.nextDouble();
		System.out.println("enter yop");
		int yop = scn.nextInt();
		Student s = new Student(id, cgpa, yop);
		return s;
	}
}
