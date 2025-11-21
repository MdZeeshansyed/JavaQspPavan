package Constructor_overriding;

public class Mainclass1 {

	public static void main(String[] args) {
		Employee1 e1 = EmployeeHelper1.createEmployee();
		EmployeeHelper1.displayEmployeeDetails(e1);
	}
}
