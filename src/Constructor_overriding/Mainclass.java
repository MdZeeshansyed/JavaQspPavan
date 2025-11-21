package Constructor_overriding;

public class Mainclass {

	public static void main(String[] args) {
		Student s1 = StudentHelper.createStudent();
		StudentHelper.displayStudentDetails(s1);
		
		Student s2 = StudentHelper.createStudent();
		StudentHelper.displayStudentDetails(s2);
	}
}
