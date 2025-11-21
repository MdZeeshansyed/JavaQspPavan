package Constructor_overriding;

import java.util.Scanner;

public class EmployeeHelper1 {
	static void displayEmployeeDetails(Employee1 e) {
		if(e!=null) {
			System.out.println("EID : "+ e.eid);
			System.out.println("CTC : "+e.ctc);
		}
	}
	static Employee1 createEmployee() {
		Scanner scn=new Scanner(System.in);
		System.out.println("Enter EID");
		int eid=scn.nextInt();
		System.out.println("Enter CTC");
		double ctc=scn.nextDouble();
		Employee1 e=new Employee1(eid, ctc);
		return e;
		
	}

}
